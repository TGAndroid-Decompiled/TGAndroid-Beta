package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class w62 extends tn9 {
    public final byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final Object n;

    public w62(g33 g33Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = g33Var;
        this.f = new ArrayList();
        this.d = context;
        for (List<c33> list : hashMap.values()) {
            for (c33 c33Var : list) {
                this.f.add(c33Var);
            }
        }
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        switch (this.c) {
            case 0:
                if (vo9Var.f == 1) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    public final x62 E(int i) {
        int l;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (x62) arrayList2.get(i);
        }
        if (this.f.isEmpty() && !arrayList.isEmpty() && i != size && i != size + 1 && (l = yw2.l(2, i, arrayList2)) < arrayList.size()) {
            return (x62) arrayList.get(l);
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
                ((e72) this.n).l0();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                e72 e72Var = (e72) obj;
                int i2 = vo9Var.f;
                View view = vo9Var.a;
                if (i2 != 0) {
                    if (i2 == 1) {
                        x62 E = E(i);
                        zwa zwaVar = (zwa) view;
                        int i3 = E.a;
                        if (i3 != 0) {
                            String str2 = E.b;
                            String str3 = E.c;
                            if (i != this.e.size() - 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            zwaVar.d(str2, str3, null, null, i3, z);
                        } else {
                            zwaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                        }
                        File file = E.f;
                        if (file != null) {
                            zwaVar.b(e72Var.j0.containsKey(file.toString()), !e72Var.m0);
                            return;
                        } else {
                            zwaVar.b(false, !e72Var.m0);
                            return;
                        }
                    }
                    return;
                }
                tr5 tr5Var = (tr5) view;
                if (e72Var.t0) {
                    tr5Var.setText(uo6.M0(2131745931, null));
                    return;
                } else {
                    tr5Var.setText(uo6.M0(2131745932, null));
                    return;
                }
            default:
                c33 c33Var = (c33) this.e.get(i);
                u5c u5cVar = (u5c) vo9Var.a;
                CharSequence m = s24.m(g33.h0(c33Var), u5cVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((g33) obj).h) {
                    str = "+" + c33Var.c;
                }
                u5cVar.c(m, str, false, false);
                return;
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View tr5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                z6c z6cVar = ((e72) this.n).c;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            tr5Var = new View(context);
                            tr5Var.setTag(-33024);
                        } else {
                            tr5Var = new qua(context, (hd9) null);
                        }
                    } else {
                        tr5Var = new zwa(1, z6cVar, context);
                    }
                } else {
                    tr5Var = new tr5(context, z6cVar);
                }
                return new vo9(tr5Var);
            default:
                return new vo9(g33.g0(context));
        }
    }

    public w62(e72 e72Var, Context context) {
        this.c = (byte) 0;
        this.n = e72Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
