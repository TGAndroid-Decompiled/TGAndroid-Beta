package defpackage;
public final class yge {
    public static final yge b = new yge((byte) 0);
    public static final yge c = new yge((byte) 1);
    public static final yge d = new yge((byte) 2);
    public static final yge e = new yge((byte) 3);
    public static final yge f = new yge((byte) 4);
    public static final yge g = new yge((byte) 5);
    public static final yge h = new yge((byte) 6);
    public static final yge i = new yge((byte) 7);
    public final byte a;

    public yge(byte b2) {
        this.a = b2;
    }

    public final boolean a(int i2) {
        eaf eafVar;
        switch (this.a) {
            case 0:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return true;
                    default:
                        return false;
                }
            case 1:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        break;
                    default:
                        switch (i2) {
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                                break;
                            default:
                                return false;
                        }
                }
                return true;
            case 2:
                if (mke.b(i2) == 0) {
                    return false;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                eafVar = null;
                            } else {
                                eafVar = eaf.ALTERNATIVE_BILLING_ACTION;
                            }
                        } else {
                            eafVar = eaf.LOCAL_PURCHASES_UPDATED_ACTION;
                        }
                    } else {
                        eafVar = eaf.PURCHASES_UPDATED_ACTION;
                    }
                } else {
                    eafVar = eaf.BROADCAST_ACTION_UNSPECIFIED;
                }
                if (eafVar == null) {
                    return false;
                }
                return true;
            case 4:
                if (i2 != 0 && i2 != 1 && i2 != 2 && i2 != 3) {
                    return false;
                }
                return true;
            case 5:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                        return true;
                    case 14:
                    case 15:
                    case 16:
                    default:
                        return false;
                }
            case 6:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return true;
                    default:
                        return false;
                }
            default:
                if (i2 != 0 && i2 != 1) {
                    return false;
                }
                return true;
        }
    }
}
