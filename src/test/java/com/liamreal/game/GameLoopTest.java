package com.liamreal.game;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.liamreal.ecs.IDGenerator;
import com.liamreal.models.ArcadeModel;
import com.liamreal.view.Viewer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

public class GameLoopTest {
    private MockedStatic<IDGenerator> mockedIDGenerator;
    
    @BeforeEach
    void setUp() throws Exception {
        mockedIDGenerator = Mockito.mockStatic(IDGenerator.class);

        mockedIDGenerator
                .when(IDGenerator::next)
                .thenReturn(0);
    }

    @AfterEach
    public void tearDown() {
        mockedIDGenerator.close();
    }

    @Test
    public void testTickUpdatesGameAndView() {
        ArcadeModel world = mock(ArcadeModel.class);
        Viewer viewer = mock(Viewer.class);

        when(world.update()).thenReturn(false);

        GameLoop loop = new GameLoop(world, viewer);

        boolean complete = loop.tick();

        assertFalse(complete);

        verify(world).update();
        verify(viewer).updateView();
    }

    @Test
    public void testInitialiseCreatesInitialEntities() {
        ArcadeModel world = new ArcadeModel();
        Viewer viewer = new Viewer(world);

        GameLoop loop = new GameLoop(world, viewer);

        assertEquals(
            0, world.getEntityManager().getEntityMap().size()
        );

        loop.initialiseGame();

        assertTrue(
            world.getEntityManager().getEntityMap().size() > 0
        );
    }
}