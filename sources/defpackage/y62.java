package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class y62 extends to9 {
    public final byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final Object n;

    public y62(i33 i33Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = i33Var;
        this.f = new ArrayList();
        this.d = context;
        for (List<e33> list : hashMap.values()) {
            for (e33 e33Var : list) {
                this.f.add(e33Var);
            }
        }
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        switch (this.c) {
            case 0:
                if (vp9Var.f == 1) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    public final z62 E(int i) {
        int l;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (z62) arrayList2.get(i);
        }
        if (this.f.isEmpty() && !arrayList.isEmpty() && i != size && i != size + 1 && (l = ax2.l(2, i, arrayList2)) < arrayList.size()) {
            return (z62) arrayList.get(l);
        }
        return null;
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                ArrayList arrayList = (ArrayList) this.h;
                int size = this.e.size();
                if (this.f.isEmpty() && !arrayList.isEmpty()) {
                    size += arrayList.size() + 2;
                }
                return size + 1;
            default:
                ArrayList arrayList2 = this.e;
                if (arrayList2 == null) {
                    return 0;
                }
                return arrayList2.size();
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i == b() - 1) {
                    return 3;
                }
                int size = this.e.size();
                if (i == size) {
                    return 2;
                }
                if (i == size + 1) {
                    return 0;
                }
                return 1;
            default:
                return 0;
        }
    }

    @Override
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((g72) this.n).l0();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                g72 g72Var = (g72) obj;
                int i2 = vp9Var.f;
                View view = vp9Var.a;
                if (i2 != 0) {
                    if (i2 == 1) {
                        z62 E = E(i);
                        aya ayaVar = (aya) view;
                        int i3 = E.a;
                        if (i3 != 0) {
                            String str2 = E.b;
                            String str3 = E.c;
                            if (i != this.e.size() - 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ayaVar.d(str2, str3, null, null, i3, z);
                        } else {
                            ayaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                        }
                        File file = E.f;
                        if (file != null) {
                            ayaVar.b(g72Var.j0.containsKey(file.toString()), !g72Var.m0);
                            return;
                        } else {
                            ayaVar.b(false, !g72Var.m0);
                            return;
                        }
                    }
                    return;
                }
                xr5 xr5Var = (xr5) view;
                if (g72Var.t0) {
                    xr5Var.setText(xo6.M0(2131745928, null));
                    return;
                } else {
                    xr5Var.setText(xo6.M0(2131745929, null));
                    return;
                }
            default:
                e33 e33Var = (e33) this.e.get(i);
                b7c b7cVar = (b7c) vp9Var.a;
                CharSequence m = u24.m(i33.h0(e33Var), b7cVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((i33) obj).h) {
                    str = "+" + e33Var.c;
                }
                b7cVar.c(m, str, false, false);
                return;
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View xr5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                h8c h8cVar = ((g72) this.n).c;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            xr5Var = new View(context);
                            xr5Var.setTag(-33024);
                        } else {
                            xr5Var = new qva(context, (dg9) null);
                        }
                    } else {
                        xr5Var = new aya(1, h8cVar, context);
                    }
                } else {
                    xr5Var = new xr5(context, h8cVar);
                }
                return new vp9(xr5Var);
            default:
                return new vp9(i33.g0(context));
        }
    }

    public y62(g72 g72Var, Context context) {
        this.c = (byte) 0;
        this.n = g72Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
