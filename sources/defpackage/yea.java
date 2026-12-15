package defpackage;

import java.util.List;
public final class yea implements Runnable {
    public final byte a;
    public final tga b;
    public final String c;
    public final List d;

    public yea(tga tgaVar, String str, List list, byte b) {
        this.a = b;
        this.b = tgaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        tga tgaVar = this.b;
        switch (b) {
            case 0:
                tgaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                tgaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}
