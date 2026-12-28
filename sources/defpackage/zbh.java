package defpackage;
public abstract class zbh {
    public static j9h a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return j9h.NEVER;
                    }
                    return j9h.FAST_IF_RADIO_AWAKE;
                }
                return j9h.UNMETERED_OR_DAILY;
            }
            return j9h.UNMETERED_ONLY;
        }
        return j9h.DEFAULT;
    }
}
