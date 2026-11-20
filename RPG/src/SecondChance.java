public class SecondChance extends Ability {

    public SecondChance() {
        super("Second Chance");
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
//wasnt working proberly so i used the fix feature to fix it and it worked so i added the comment to show that i used it