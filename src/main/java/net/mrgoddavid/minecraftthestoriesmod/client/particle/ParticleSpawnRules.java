package net.mrgoddavid.minecraftthestoriesmod.client.particle;

/**
 * @author Mr. GodDavid
 * @since 12/3/2026
 */
public interface ParticleSpawnRules {

    /**
     * @author Mr. GodDavid
     * @since 12/3/2026
     */
    enum TRIANGLE_SPAWN_RULES implements ParticleSpawnRules {
        /**
         * Spawn particle in a normal triangle. (The user needs to define the coordinate offset around the living
         * entity.)
         */
        TRIANGLE_VERTEX,
        /**
         * Spawn particle in a normal triangle continuously. (The user needs to define the coordinate offset around the
         * living entity.)
         */
        TRIANGLE_VERTEX_CONTINUOUS,
    }

    /**
     * @author Mr. GodDavid
     * @since 12/3/2026
     */
    enum EQUILIBRIUM_SPAWN_RULES implements ParticleSpawnRules {
        /**
         * Spawn particle in a shape of equilibrium triangle around the living entity.
         */
        EQUILIBRIUM_TRIANGLE_VERTEX,
        /**
         * Continuously spawn particle on each side of an equilibrium triangle.
         */
        EQUILIBRIUM_TRIANGLE_CONTINUOUS,
    }

    /**
     * @author Mr. GodDavid
     * @since 12/3/2026
     */
    enum TRIANGLE_FILL_RULES implements ParticleSpawnRules {
        /**
         * Fill the triangular region with normal triangle offset. (The user needs to define the coordinate offsets
         * around
         * the center of the living entity.
         */
        FILL_TRIANGLE_VERTEX,
        /**
         * Fill the particle in a normal triangle continuously. (The user needs to define the coordinate offset around
         * the
         * living entity.)
         */
        FILL_TRIANGLE_VERTEX_CONTINUOUS,
    }

    /**
     * @author Mr. GodDavid
     * @since 12/3/2026
     */
    enum EQUILIBRIUM_TRIANGLE_FILL_RULES implements ParticleSpawnRules {
        /**
         * Fill the region that is formed in an equilibrium triangle shape.
         */
        FILL_EQUILIBRIUM_TRIANGLE_VERTEX,
        /**
         * Fill the region that is formed in an equilibrium triangle shape. The number of particles on each side is
         * defined
         * by the user.
         */
        FILL_EQUILIBRIUM_TRIANGLE_CONTINUOUS;
    }

    /**
     * @author Mr. GodDavid
     * @since 12/3/2026
     */
    enum CIRCLE_SPAWN_RULES implements ParticleSpawnRules {
        /**
         * Spawns in a circle in 8 directions (north, northeast, east, southeast, south, southwest, west, and northwest)
         */
        CIRCLE_EIGHT_DIR,
        /**
         * Spawns in a circle in 16 directions.
         */
        CIRCLE_SIXTEEN_DIR,
    }

    /**
     * @author Mr. GodDavid
     * @since 12/3/2026
     */
    enum CIRCLE_FILL_RULES implements ParticleSpawnRules {
        /**
         * Fill the circular region with eight-dir circle offset coordinate offsets.
         */
        FILL_CIRCLE_EIGHT_DIR,
        /**
         * Fill the circular region with sixteen-dir circle offset coordinate offsets.
         */
        FILL_CIRCLE_SIXTEEN_DIR,
    }

    /**
     * @author Mr. GodDavid
     * @since 12/3/2026
     */
    enum SQUARE_SPAWN_RULES implements ParticleSpawnRules {
        /**
         * Four corners of a square around the entity.
         */
        SQUARE_CORNER_DIR,
        /**
         * Four corners around the entity plus the midpoints between each of the adjacent corner.
         */
        SQUARE_EIGHT_PARTICLES_DIR,
        /**
         * Fill in side of square around the living entity.
         */
        SQUARE_SIDES_FILL_IN,
    }
}
