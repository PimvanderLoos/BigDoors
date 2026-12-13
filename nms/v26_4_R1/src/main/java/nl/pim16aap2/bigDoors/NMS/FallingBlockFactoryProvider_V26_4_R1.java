package nl.pim16aap2.bigDoors.NMS;

/**
 * Provides the Minecraft 26.4 {@link FallingBlockFactory} for Spigot and Paper.
 */
public class FallingBlockFactoryProvider_V26_4_R1
{
    /**
     * Creates the factory after initializing block data conversion for the current server build.
     *
     * @return A new factory, or {@code null} if block data conversion fails to initialize.
     */
    public static FallingBlockFactory getFactory()
    {
        if (!checkPreconditions())
        {
            return null;
        }

        return new FallingBlockFactory_V26_4_R1();
    }

    private static boolean checkPreconditions()
    {
        try
        {
            return CraftBlockDataFactory_V26_4_R1.isInitialized();
        }
        catch (Throwable t)
        {
            t.printStackTrace();
            return false;
        }
    }
}
