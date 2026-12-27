package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLRPC;
public final class wfe {
    public static final wfe[] f = new wfe[4];
    public final int a;
    public final LongSparseLongArray b = new LongSparseLongArray();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final vfe e = new vfe(this);

    public wfe(int i) {
        this.a = i;
    }

    public final void a(oo9 oo9Var) {
        long j;
        TLRPC.UserStatus userStatus;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = this.c;
        arrayList.clear();
        for (int i = 0; i < oo9Var.getChildCount(); i++) {
            View childAt = oo9Var.getChildAt(i);
            if (childAt instanceof vl3) {
                j = ((vl3) childAt).getDialogId();
            } else if (childAt instanceof jfe) {
                j = ((jfe) childAt).getDialogId();
            } else {
                j = 0;
            }
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            LongSparseLongArray longSparseLongArray = this.b;
            int i3 = this.a;
            if (i2 > 0) {
                TLRPC.User b2 = kq7.w1(i3).b2(Long.valueOf(j));
                if (b2 != null && !b2.bot && !b2.self && !b2.contact && (userStatus = b2.status) != null && !(userStatus instanceof TLRPC.TL_userStatusEmpty) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            } else {
                TLRPC.Chat O0 = kq7.w1(i3).O0(Long.valueOf(-j));
                if (yg2.T(O0) && !yg2.p0(O0) && currentTimeMillis - longSparseLongArray.get(j, 0L) > 3600000) {
                    longSparseLongArray.put(j, currentTimeMillis);
                    arrayList.add(Long.valueOf(j));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.d.addAll(arrayList);
            vfe vfeVar = this.e;
            an.r(vfeVar);
            an.i3(vfeVar, 300L);
        }
    }
}
