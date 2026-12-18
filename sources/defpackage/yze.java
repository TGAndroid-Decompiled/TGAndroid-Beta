package defpackage;
public abstract class yze {
    public static hxe a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return hxe.NEVER;
                    }
                    return hxe.FAST_IF_RADIO_AWAKE;
                }
                return hxe.UNMETERED_OR_DAILY;
            }
            return hxe.UNMETERED_ONLY;
        }
        return hxe.DEFAULT;
    }
}
