package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class zh4 extends p99 {
    public final Context r;
    public final byte s;
    public final fi4 w;

    public zh4(fi4 fi4Var, Context context, int i) {
        this.w = fi4Var;
        this.r = context;
        this.s = i;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(u99 u99Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        fi4 fi4Var = this.w;
        ArrayList arrayList = fi4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) fi4Var.r.get(arrayList.get(i))).size();
        if (i == 0) {
            i2 = 0;
        }
        return size + i2;
    }

    @Override
    public final int P(int i, int i2) {
        if (i >= this.w.n.size()) {
            return 2;
        }
        if (i != 0 && i2 == 0) {
            return 0;
        }
        byte b = this.s;
        if (b != 2 && b != 4) {
            return 1;
        }
        return 3;
    }

    @Override
    public final int R() {
        fi4 fi4Var = this.w;
        ArrayList arrayList = fi4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !fi4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        fi4 fi4Var = this.w;
        ArrayList arrayList = fi4Var.n;
        if (view == null) {
            view = new h75(this.r, null);
            view.setBackgroundColor(brb.w0(null, brb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            h75 h75Var = (h75) view;
            h75Var.setText(nd6.e0(((s67) ((ArrayList) fi4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, xa9 xa9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, xa9 xa9Var) {
        boolean z;
        boolean z2;
        fi4 fi4Var = this.w;
        ArrayList arrayList = fi4Var.n;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) fi4Var.r.get((String) arrayList.get(i));
            int i4 = xa9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        pha phaVar = (pha) view;
                        s67 s67Var = (s67) arrayList2.get(i2);
                        if (phaVar.getMessage() != null && phaVar.getMessage().e1() == s67Var.e1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && fi4Var.N)) {
                            z3 = true;
                        }
                        phaVar.f(s67Var, z3);
                        phaVar.getViewTreeObserver().addOnPreDrawListener(new t42(this, phaVar, s67Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                tha thaVar = (tha) view;
                s67 s67Var2 = (s67) arrayList2.get(i2);
                if (thaVar.getMessage() != null && thaVar.getMessage().e1() == s67Var2.e1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && fi4Var.N)) {
                    z = true;
                }
                thaVar.c(s67Var2, z);
                thaVar.getViewTreeObserver().addOnPreDrawListener(new t42(this, thaVar, s67Var2, z3, (byte) 2));
                return;
            }
            ((h75) view).setText(nd6.e0(((s67) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        FrameLayout h75Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new yh4(this, context);
                } else {
                    xl4 xl4Var = new xl4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        xl4Var.setViewType(3);
                    } else {
                        xl4Var.setViewType(4);
                    }
                    xl4Var.setIsSingleCell(true);
                    frameLayout = xl4Var;
                }
                return ow6.h(frameLayout, frameLayout, -1, -2);
            }
            h75Var = new tha(2, null, context);
        } else {
            h75Var = new h75(context, null);
        }
        frameLayout = h75Var;
        return ow6.h(frameLayout, frameLayout, -1, -2);
    }
}
