package work.lclpnet.kibu.cmd.type;

/**
 * Implemented by {@link net.minecraft.commands.Commands} via mixin.
 * <p>
 * Since 26.4, {@code Commands} converts the command tree into a {@code ParseBox} (execution) and a
 * {@code SuggestionBox} (client sync / suggestions) once, when it is constructed. Commands added to or removed from
 * the source dispatcher afterwards have no effect until the boxes are rebuilt.
 */
public interface KibuRebuildableCommands {

    /**
     * Rebuild the parse and suggestion trees from the source command dispatcher.
     */
    void kibu$rebuild();
}
