package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class wzf implements Runnable {
    public final byte a;
    public final zzf b;
    public final yzf c;

    public wzf(zzf zzfVar, yzf yzfVar, byte b) {
        this.a = b;
        this.b = zzfVar;
        this.c = yzfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yzf yzfVar = this.c;
        zzf zzfVar = this.b;
        switch (b) {
            case 0:
                if (((yzf) zzfVar.c) == yzfVar) {
                    zzfVar.d = null;
                    zzfVar.l(yzfVar);
                    return;
                }
                return;
            case 1:
                if (((yzf) zzfVar.c) == yzfVar) {
                    wzf wzfVar = (wzf) zzfVar.d;
                    if (wzfVar != null) {
                        nm.r(wzfVar);
                        zzfVar.d = null;
                    }
                    int i = yzfVar.d;
                    if (i == 0) {
                        zzfVar.l(yzfVar);
                        return;
                    }
                    wzf wzfVar2 = new wzf(zzfVar, yzfVar, (byte) 2);
                    zzfVar.e = wzfVar2;
                    nm.i3(wzfVar2, 20000L);
                    ao2 ao2Var = yzfVar.a;
                    ((ConnectionsManager) ao2Var.b).checkWebProxyInternal(yzfVar.b, i, new xzf(zzfVar, yzfVar));
                    return;
                }
                return;
            default:
                if (((yzf) zzfVar.c) == yzfVar) {
                    zzfVar.e = null;
                    zzfVar.l(yzfVar);
                    return;
                }
                return;
        }
    }
}
