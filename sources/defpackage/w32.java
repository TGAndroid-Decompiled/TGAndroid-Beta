package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class w32 extends p99 {
    public final int r = aec.t0;
    public final Context s;
    public final c42 w;

    public w32(c42 c42Var, Context context) {
        this.w = c42Var;
        this.s = context;
    }

    @Override
    public final int M(int i) {
        if (i == 0 || i == R() - 1) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = this.r;
        HashMap hashMap = rw2.r(i3).c0;
        ArrayList arrayList = rw2.r(i3).d0;
        if (i2 < arrayList.size()) {
            return ((ArrayList) hashMap.get(arrayList.get(i2))).size();
        }
        return 0;
    }

    @Override
    public final Object O(int i, int i2) {
        if (i == 0) {
            return null;
        }
        int i3 = i - 1;
        int i4 = this.r;
        HashMap hashMap = rw2.r(i4).c0;
        ArrayList arrayList = rw2.r(i4).d0;
        if (i3 < arrayList.size()) {
            ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i3));
            if (i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
        }
        return null;
    }

    @Override
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i == R() - 1) {
            return 2;
        }
        return 0;
    }

    @Override
    public final int R() {
        return rw2.r(this.r).d0.size() + 2;
    }

    @Override
    public final boolean V(int i, int i2, xa9 xa9Var) {
        if (i != 0 && i != R() - 1) {
            int i3 = this.r;
            if (i2 < ((ArrayList) rw2.r(i3).c0.get(rw2.r(i3).d0.get(i - 1))).size()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, xa9 xa9Var) {
        TLRPC.User user;
        if (xa9Var.f == 0) {
            b42 b42Var = (b42) xa9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof ow2) {
                ow2 ow2Var = (ow2) O;
                user = ow2Var.m;
                if (user == null) {
                    b42Var.setCurrentId(ow2Var.a);
                    b42Var.a(null, rw2.m(0, ow2Var.i, ow2Var.j), new u32(ow2Var, (byte) 0), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) O;
            }
            if (user != null) {
                b42Var.a(user, null, new v32(user, (byte) 0), z);
            }
            boolean containsKey = this.w.x.containsKey(s32.a(O));
            vh2 vh2Var = b42Var.d;
            if (vh2Var.getVisibility() != 0) {
                vh2Var.setVisibility(0);
            }
            vh2Var.a(containsKey, false);
        }
    }

    @Override
    public final void f() {
        X(false);
        this.w.R();
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View b42Var;
        Context context = this.s;
        if (i != 0) {
            if (i != 1) {
                b42Var = new View(context);
                b42Var.setTag(-33024);
            } else {
                b42Var = new View(context);
                b42Var.setLayoutParams(new ja9(-1, hm.L(56.0f)));
                b42Var.setTag(-33024);
            }
        } else {
            b42Var = new b42(context, this.w.a);
        }
        return new xa9(b42Var);
    }
}
