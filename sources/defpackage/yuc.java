package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
public final class yuc {
    public final Context a;
    public final int b;
    public final jz0 c;
    public final String d;
    public final TL_fragment.TL_collectibleInfo e;
    public final f6c f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList i;
    public final long j;
    public final TLRPC.User k;
    public Runnable l;
    public d51 m;

    public yuc(Context context, int i, jz0 jz0Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, ArrayList arrayList, f6c f6cVar) {
        long n;
        ArrayList arrayList2;
        TLRPC.Chat M0;
        ArrayList arrayList3;
        this.a = context;
        this.b = i;
        this.c = jz0Var;
        this.d = str;
        this.e = tL_collectibleInfo;
        this.i = arrayList;
        this.f = f6cVar;
        TLRPC.Peer peer = tL_collectibleInfo.assigned_to;
        if (peer == null) {
            n = 0;
        } else {
            n = gl3.n(peer);
        }
        this.j = n;
        ep7 s1 = ep7.s1(i);
        ArrayList arrayList4 = s1.y;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList4.get(i2);
            i2++;
            TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
            if (gl3.y(dialog.id) && (M0 = s1.M0(Long.valueOf(-dialog.id))) != null && dg2.T(M0) && !dg2.r0(M0) && dg2.t0(M0) && (M0.creator || M0.admin_rights != null)) {
                if (dg2.V(M0)) {
                    arrayList3 = this.g;
                } else {
                    arrayList3 = this.h;
                }
                arrayList3.add(M0);
            }
        }
        long j = this.j;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 < 0) {
            TLRPC.Chat M02 = s1.M0(Long.valueOf(-j));
            if (M02 != null && !this.g.contains(M02) && !this.h.contains(M02)) {
                if (dg2.V(M02)) {
                    arrayList2 = this.g;
                } else {
                    arrayList2 = this.h;
                }
                arrayList2.add(0, M02);
            }
        } else if (i3 > 0 && j != ztc.h(i).e()) {
            TLRPC.User X1 = s1.X1(Long.valueOf(this.j));
            if (X1 != null && X1.bot) {
                if (!arrayList.contains(X1)) {
                    arrayList.add(0, X1);
                    return;
                }
                return;
            }
            this.k = X1;
        }
    }
}
