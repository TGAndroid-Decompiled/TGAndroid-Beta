package defpackage;

import java.util.List;
public final class wea implements Runnable {
    public final byte a;
    public final rga b;
    public final String c;
    public final List d;

    public wea(rga rgaVar, String str, List list, byte b) {
        this.a = b;
        this.b = rgaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        rga rgaVar = this.b;
        switch (b) {
            case 0:
                rgaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                rgaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}
