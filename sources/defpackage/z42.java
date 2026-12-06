package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class z42 extends be9 {
    public final byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final Object n;

    public z42(m03 m03Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = m03Var;
        this.f = new ArrayList();
        this.d = context;
        for (List<i03> list : hashMap.values()) {
            for (i03 i03Var : list) {
                this.f.add(i03Var);
            }
        }
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        switch (this.c) {
            case 0:
                if (ef9Var.f == 1) {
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
        if (this.f.isEmpty() && !arrayList.isEmpty() && i != size && i != size + 1 && (j = gu2.j(2, i, arrayList2)) < arrayList.size()) {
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
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                h52 h52Var = (h52) obj;
                int i2 = ef9Var.f;
                View view = ef9Var.a;
                if (i2 != 0) {
                    if (i2 == 1) {
                        a52 E = E(i);
                        hma hmaVar = (hma) view;
                        int i3 = E.a;
                        if (i3 != 0) {
                            String str2 = E.b;
                            String str3 = E.c;
                            if (i != this.e.size() - 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            hmaVar.d(str2, str3, null, null, i3, z);
                        } else {
                            hmaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                        }
                        File file = E.f;
                        if (file != null) {
                            hmaVar.b(h52Var.g0.containsKey(file.toString()), !h52Var.j0);
                            return;
                        } else {
                            hmaVar.b(false, !h52Var.j0);
                            return;
                        }
                    }
                    return;
                }
                vj5 vj5Var = (vj5) view;
                if (h52Var.q0) {
                    vj5Var.setText(fg6.M0(2131746042, null));
                    return;
                } else {
                    vj5Var.setText(fg6.M0(2131746043, null));
                    return;
                }
            default:
                i03 i03Var = (i03) this.e.get(i);
                iub iubVar = (iub) ef9Var.a;
                CharSequence m = yx3.m(m03.a0(i03Var), iubVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((m03) obj).h) {
                    str = "+" + i03Var.c;
                }
                iubVar.c(m, str, false, false);
                return;
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View vj5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                nvb nvbVar = ((h52) this.n).c;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            vj5Var = new View(context);
                            vj5Var.setTag(-33024);
                        } else {
                            vj5Var = new xja(context, (to9) null);
                        }
                    } else {
                        vj5Var = new hma(1, nvbVar, context);
                    }
                } else {
                    vj5Var = new vj5(context, nvbVar);
                }
                return new ef9(vj5Var);
            default:
                return new ef9(m03.Z(context));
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
