package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class y32 extends t99 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public x32 f;
    public int h;
    public final c42 n;

    public y32(c42 c42Var, Context context) {
        this.n = c42Var;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 >= 0 && i2 < this.d.size()) {
            return this.d.get(i2);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.size() + 2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == b() - 1) {
            return 2;
        }
        return 0;
    }

    @Override
    public final void f() {
        super.f();
        this.n.R();
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        TLRPC.User user;
        if (xa9Var.f == 0) {
            b42 b42Var = (b42) xa9Var.a;
            if (i != b() - 2) {
                z = true;
            } else {
                z = false;
            }
            Object E = E(i);
            if (E instanceof ow2) {
                ow2 ow2Var = (ow2) E;
                user = ow2Var.m;
                if (user == null) {
                    b42Var.setCurrentId(ow2Var.a);
                    b42Var.a(null, (CharSequence) this.e.get(i - 1), new u32(ow2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                b42Var.a(user, (CharSequence) this.e.get(i - 1), new v32(user, (byte) 1), z);
            }
            boolean containsKey = this.n.x.containsKey(s32.a(E));
            vh2 vh2Var = b42Var.d;
            if (vh2Var.getVisibility() != 0) {
                vh2Var.setVisibility(0);
            }
            vh2Var.a(containsKey, false);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View b42Var;
        Context context = this.c;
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
            b42Var = new b42(context, this.n.a);
        }
        return new xa9(b42Var);
    }
}
