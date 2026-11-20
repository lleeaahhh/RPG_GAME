public class DoubleDown extends Ability {

    public DoubleDown() {
        super("Double Down");
    }

    public void use(Player p, Game g) {
        if (uses-- > 0) {
            try {
                java.lang.reflect.Field secondChance = Player.class.getDeclaredField("secondChance");
                secondChance.setAccessible(true);
                secondChance.setBoolean(p, true);
            } catch (ReflectiveOperationException e) {
                throw new IllegalStateException("Player does not expose a secondChance flag", e);
            }
        }
    }
}