package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class z72 implements o32 {
    public final byte a;
    public final s12 b;
    public final ss7 c;

    public z72(ss7 ss7Var, s12 s12Var, byte b) {
        this.a = b;
        this.c = ss7Var;
        this.b = s12Var;
    }

    @Override
    public final void E() {
        byte b = this.a;
        ss7 ss7Var = this.c;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.intent.action.GET_CONTENT");
                    intent.setType("*/*");
                    ((b82) ss7Var).d.n1.startActivityForResult(intent, 21);
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                try {
                    Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
                    intent2.setType("*/*");
                    ((zk9) ss7Var).startActivityForResult(intent2, 21);
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }

    @Override
    public final void Z() {
        byte b = this.a;
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        byte b = this.a;
        s12 s12Var = this.b;
        String str2 = null;
        ss7 ss7Var = this.c;
        switch (b) {
            case 0:
                om9 om9Var = ((b82) ss7Var).N;
                if (!arrayList.isEmpty()) {
                    om9Var.g2((String) arrayList.get(0));
                } else if (!arrayList3.isEmpty()) {
                    z77 z77Var = (z77) arrayList3.get(0);
                    om9Var.getClass();
                    if (z77Var != null && z77Var.I0() != null) {
                        TLRPC.Document I0 = z77Var.I0();
                        fac facVar = z77Var.k;
                        if (facVar != null) {
                            str2 = facVar.attachPath;
                        }
                        om9Var.h2(I0, str2);
                    }
                }
                s12Var.V(true);
                return;
            default:
                zk9 zk9Var = (zk9) ss7Var;
                if (!arrayList.isEmpty()) {
                    zk9Var.T.g2((String) arrayList.get(0));
                } else if (!arrayList3.isEmpty()) {
                    om9 om9Var2 = zk9Var.T;
                    z77 z77Var2 = (z77) arrayList3.get(0);
                    om9Var2.getClass();
                    if (z77Var2 != null && z77Var2.I0() != null) {
                        TLRPC.Document I02 = z77Var2.I0();
                        fac facVar2 = z77Var2.k;
                        if (facVar2 != null) {
                            str2 = facVar2.attachPath;
                        }
                        om9Var2.h2(I02, str2);
                    }
                }
                s12Var.V(true);
                return;
        }
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        byte b = this.a;
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void a(ArrayList arrayList, boolean z, int i, long j) {
    }

    private final void b(ArrayList arrayList, boolean z, int i, long j) {
    }
}
