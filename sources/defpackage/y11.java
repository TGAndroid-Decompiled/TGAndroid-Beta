package defpackage;

import java.util.Arrays;
import java.util.List;
public final class y11 extends z11 {
    public static final List c = Arrays.asList(new y11((byte) 2), new y11((byte) 3), new y11((byte) 4), new y11((byte) 1), new y11((byte) 0));
    public final byte b;

    public y11(byte b) {
        this.b = b;
    }

    public static y11 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (y11) list.get(i);
        }
        ka5.j("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
        return null;
    }

    @Override
    public final float a() {
        return 1.0f;
    }

    @Override
    public final int d() {
        switch (this.b) {
            case 0:
                return 2131232543;
            case 1:
                return 2131232261;
            case 2:
                return 2131232544;
            case 3:
                return 2131232549;
            default:
                return 2131232551;
        }
    }

    @Override
    public final String h(int i) {
        if (i != 0 && i != 1) {
            if (i != 2) {
                return null;
            }
            return "brush";
        }
        return "shape";
    }

    public final int l() {
        switch (this.b) {
            case 0:
                return 2131232543;
            case 1:
                return 2131232262;
            case 2:
                return 2131232545;
            case 3:
                return 2131232550;
            default:
                return 2131232552;
        }
    }

    public final String m() {
        switch (this.b) {
            case 0:
                return fg6.M0(2131747351, null);
            case 1:
                return fg6.M0(2131747349, null);
            case 2:
                return fg6.M0(2131747348, null);
            case 3:
                return fg6.M0(2131747337, null);
            default:
                return fg6.M0(2131747336, null);
        }
    }

    public final int n() {
        switch (this.b) {
            case 0:
                return 4;
            case 1:
                return 3;
            case 2:
                return 0;
            case 3:
                return 1;
            default:
                return 2;
        }
    }
}
