package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class z42 extends xe9 {
    public final byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final Object n;

    public z42(o03 o03Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = o03Var;
        this.f = new ArrayList();
        this.d = context;
        for (List<k03> list : hashMap.values()) {
            for (k03 k03Var : list) {
                this.f.add(k03Var);
            }
        }
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        switch (this.c) {
            case 0:
                if (zf9Var.f == 1) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    public final a52 E(int i) {
        int j;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (a52) arrayList2.get(i);
        }
        if (this.f.isEmpty() && !arrayList.isEmpty() && i != size && i != size + 1 && (j = ku2.j(2, i, arrayList2)) < arrayList.size()) {
            return (a52) arrayList.get(j);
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
                ((h52) this.n).l0();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                h52 h52Var = (h52) obj;
                int i2 = zf9Var.f;
                View view = zf9Var.a;
                if (i2 != 0) {
                    if (i2 == 1) {
                        a52 E = E(i);
                        wma wmaVar = (wma) view;
                        int i3 = E.a;
                        if (i3 != 0) {
                            String str2 = E.b;
                            String str3 = E.c;
                            if (i != this.e.size() - 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            wmaVar.d(str2, str3, null, null, i3, z);
                        } else {
                            wmaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                        }
                        File file = E.f;
                        if (file != null) {
                            wmaVar.b(h52Var.g0.containsKey(file.toString()), !h52Var.j0);
                            return;
                        } else {
                            wmaVar.b(false, !h52Var.j0);
                            return;
                        }
                    }
                    return;
                }
                yk5 yk5Var = (yk5) view;
                if (h52Var.q0) {
                    yk5Var.setText(jh6.M0(2131746025, null));
                    return;
                } else {
                    yk5Var.setText(jh6.M0(2131746026, null));
                    return;
                }
            default:
                k03 k03Var = (k03) this.e.get(i);
                avb avbVar = (avb) zf9Var.a;
                CharSequence m = ay3.m(o03.b0(k03Var), avbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((o03) obj).h) {
                    str = "+" + k03Var.c;
                }
                avbVar.c(m, str, false, false);
                return;
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View yk5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                ewb ewbVar = ((h52) this.n).c;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            yk5Var = new View(context);
                            yk5Var.setTag(-33024);
                        } else {
                            yk5Var = new mka(context, (gp9) null);
                        }
                    } else {
                        yk5Var = new wma(1, ewbVar, context);
                    }
                } else {
                    yk5Var = new yk5(context, ewbVar);
                }
                return new zf9(yk5Var);
            default:
                return new zf9(o03.a0(context));
        }
    }

    public z42(h52 h52Var, Context context) {
        this.c = (byte) 0;
        this.n = h52Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
