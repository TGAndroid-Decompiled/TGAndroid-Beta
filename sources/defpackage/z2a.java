package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public abstract class z2a extends xe9 {
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public ArrayList I;
    public String J;
    public int K;
    public Context c;
    public ArrayList d;
    public ArrayList e;
    public g3a f;
    public vn6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i != 0 && i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        g3a g3aVar = this.f;
        int size3 = g3aVar.e.size();
        ArrayList arrayList = g3aVar.j;
        int size4 = arrayList.size();
        if (i >= 0 && i < size) {
            return this.d.get(i);
        }
        int i2 = i - size;
        if (size2 > 0) {
            if (i2 != 0) {
                if (i2 > 0 && i2 <= size2) {
                    return this.I.get(i2 - 1);
                }
                i2 -= size2 + 1;
            } else {
                return null;
            }
        }
        if (i2 >= 0 && i2 < size4) {
            return arrayList.get(i2);
        }
        int i3 = i2 - size4;
        if (i3 > 0 && i3 <= size3) {
            return g3aVar.e.get(i3 - 1);
        }
        return null;
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        this.d.clear();
        this.I.clear();
        this.e.clear();
        if (this.r) {
            this.f.g(null, true, false, this.s, this.w, this.y, this.x, 0, 0);
        }
        f();
        if (!TextUtils.isEmpty(str)) {
            Timer timer2 = new Timer();
            this.n = timer2;
            timer2.schedule(new m03(this, str, (byte) 3), 200L, 300L);
        }
    }

    @Override
    public final int b() {
        g3a g3aVar = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = g3aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = g3aVar.j.size();
        if (size3 != 0) {
            return size + size3;
        }
        return size;
    }

    @Override
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        if (E instanceof String) {
            if ("section".equals((String) E)) {
                return 1;
            }
            return 2;
        } else if (E instanceof mx2) {
            return 3;
        } else {
            return 0;
        }
    }

    @Override
    public final void t(defpackage.zf9 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z2a.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        b39 b39Var;
        View view;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            view = new btb(16, context, false);
                        } else {
                            ao4 ao4Var = new ao4(context, null);
                            ao4Var.setIsSingleCell(true);
                            ao4Var.setViewType(29);
                            hxb.h(jwb.d6, null, ao4Var);
                            b39Var = ao4Var;
                        }
                    } else {
                        view = new n82(context, (byte) 23);
                        view.setId(9);
                        view.setTag(-33024);
                    }
                    return new zf9(view);
                }
                b39 b39Var2 = new b39(context, null);
                b39Var2.N0 = true;
                b39Var2.F0 = true;
                b39Var = b39Var2;
            } else {
                ab5 ab5Var = new ab5(26, null, context);
                ab5Var.setNoBackground(true);
                b39Var = ab5Var;
            }
        } else {
            b39 b39Var3 = new b39(context, null);
            b39Var3.N0 = true;
            b39Var3.F0 = true;
            b39Var = b39Var3;
        }
        view = b39Var;
        return new zf9(view);
    }
}
