package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
public final class yc4 extends xfc {
    static {
        xfc.h(new xfc());
    }

    public static yfc i(zc4 zc4Var) {
        boolean z;
        char c;
        yfc L = yfc.L(yc4.class);
        L.H = zc4Var;
        StringBuilder sb = new StringBuilder(zc4Var.b);
        sb.append('|');
        sb.append(zc4Var.d);
        sb.append('|');
        sb.append((CharSequence) zc4Var.c);
        sb.append("|null|");
        sb.append(zc4Var.g);
        sb.append('|');
        boolean z2 = false;
        if (zc4Var.h != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ArrayList arrayList = zc4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xc4 xc4Var = (xc4) obj;
            sb.append('|');
            sb.append(xc4Var.a);
            if (zc4Var.j.contains(xc4Var.a)) {
                c = '+';
            } else {
                c = '-';
            }
            sb.append(c);
        }
        ArrayList arrayList2 = zc4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((vc4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        if (zc4Var.m != null) {
            z2 = true;
        }
        sb.append(z2);
        L.I = sb.toString();
        return L;
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        boolean z2;
        boolean z3;
        boolean z4;
        Boolean bool;
        bd4 bd4Var = (bd4) view;
        zc4 zc4Var = (zc4) yfcVar.H;
        View view2 = bd4.P;
        zc4 zc4Var2 = bd4Var.L;
        int i = 0;
        if (zc4Var2 != null && zc4Var2.a.equals(zc4Var.a)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && !TextUtils.equals(bd4Var.M, zc4Var.b)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z2 || (zc4Var.m == null && (bd4Var.G < 1.0f || bd4Var.J != null))) {
            ValueAnimator valueAnimator = bd4Var.J;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                bd4Var.J.cancel();
                bd4Var.J = null;
            }
            if (bd4Var.G < 1.0f) {
                bd4Var.G = 1.0f;
                for (int i2 = 0; i2 < bd4Var.getChildCount(); i2++) {
                    bd4Var.getChildAt(i2).setAlpha(1.0f);
                }
                bd4Var.requestLayout();
            }
            ValueAnimator valueAnimator2 = bd4Var.K;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            for (int i3 = 0; i3 < bd4Var.getChildCount(); i3++) {
                bd4Var.getChildAt(i3).setAlpha(1.0f);
                bd4Var.getChildAt(i3).setTranslationY(0.0f);
            }
        }
        bd4Var.L = zc4Var;
        if (z3) {
            bd4Var.M = zc4Var.b;
            dy3 dy3Var = new dy3(bd4Var, (byte) 15);
            if (bd4Var.isAttachedToWindow() && bd4Var.getHeight() != 0) {
                ValueAnimator valueAnimator3 = bd4Var.K;
                if (valueAnimator3 != null) {
                    valueAnimator3.removeAllListeners();
                    bd4Var.K.cancel();
                }
                int height = bd4Var.getHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                bd4Var.K = ofFloat;
                ofFloat.addUpdateListener(new dc4(bd4Var, (byte) 1));
                ofFloat.addListener(new uc4(bd4Var, height, dy3Var, (byte) 0));
                ofFloat.setDuration(130L);
                ofFloat.setInterpolator(n63.g);
                ofFloat.start();
            } else {
                ValueAnimator valueAnimator4 = bd4Var.K;
                if (valueAnimator4 != null) {
                    valueAnimator4.cancel();
                }
                dy3Var.run();
            }
        } else if (z2 && bd4Var.M != null) {
            TextView textView = bd4Var.c;
            ArrayList arrayList = bd4Var.e;
            ArrayList arrayList2 = zc4Var.i;
            ArrayList arrayList3 = zc4Var.l;
            int size = arrayList2.size();
            ArrayList arrayList4 = bd4Var.d;
            if (size == arrayList4.size() && arrayList3.size() == arrayList.size()) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i4 = 0;
            while (true) {
                if (z4) {
                    if (i4 < arrayList4.size()) {
                        if (TextUtils.equals((String) ((wc4) arrayList4.get(i4)).getTag(), ((xc4) arrayList2.get(i4)).a) && TextUtils.equals(((wc4) arrayList4.get(i4)).getText().toString(), ((xc4) arrayList2.get(i4)).b.toString())) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i4++;
                    } else {
                        if (!TextUtils.equals(textView.getText(), zc4Var.c)) {
                            String str = zc4Var.c;
                            textView.animate().cancel();
                            textView.animate().alpha(0.0f).setDuration(125L).withEndAction(new h24(bd4Var, str, (byte) 14)).start();
                        }
                        View view3 = bd4Var.h;
                        if ((view3 instanceof nc4) && (bool = zc4Var.f) != null) {
                            nc4 nc4Var = (nc4) view3;
                            boolean booleanValue = bool.booleanValue();
                            if (booleanValue != nc4Var.a) {
                                long uptimeMillis = SystemClock.uptimeMillis();
                                if (nc4Var.isAttachedToWindow()) {
                                    nc4Var.b = nc4Var.a;
                                    nc4Var.c = nc4Var.s;
                                    nc4Var.d = uptimeMillis;
                                } else {
                                    nc4Var.d = -1L;
                                }
                                nc4Var.a = booleanValue;
                                nc4Var.s = uptimeMillis;
                                nc4Var.invalidate();
                            }
                        }
                        bd4Var.setSubtitle(null);
                        bd4Var.setClose(zc4Var.h);
                        for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                            ((wc4) arrayList4.get(i5)).a(zc4Var.j.contains(((xc4) arrayList2.get(i5)).a), true);
                        }
                        while (i < arrayList.size()) {
                            ad4 ad4Var = (ad4) arrayList.get(i);
                            vc4 vc4Var = (vc4) arrayList3.get(i);
                            if (!TextUtils.equals(ad4Var.getText(), vc4Var.a)) {
                                ad4Var.setText(vc4Var.a);
                            }
                            ad4Var.setEnabled(true);
                            i++;
                        }
                    }
                } else {
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj = arrayList4.get(i6);
                        i6++;
                        wc4 wc4Var = (wc4) obj;
                        if (wc4Var.getTag() instanceof String) {
                            hashSet.add((String) wc4Var.getTag());
                        }
                    }
                    int height2 = bd4Var.getHeight();
                    bd4Var.a(zc4Var);
                    if (bd4Var.isAttachedToWindow() && height2 > 0 && bd4Var.J == null) {
                        int size3 = arrayList4.size();
                        while (i < size3) {
                            Object obj2 = arrayList4.get(i);
                            i++;
                            wc4 wc4Var2 = (wc4) obj2;
                            if (!hashSet.contains(wc4Var2.getTag())) {
                                wc4Var2.setAlpha(0.0f);
                            }
                        }
                        ValueAnimator valueAnimator5 = bd4Var.K;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        bd4Var.H = height2;
                        bd4Var.I = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        bd4Var.K = ofFloat2;
                        ofFloat2.addUpdateListener(new zk(bd4Var, hashSet, (byte) 16));
                        ofFloat2.addListener(new ji2(bd4Var, (byte) 25));
                        ofFloat2.setDuration(320L);
                        ofFloat2.setInterpolator(n63.h);
                        ofFloat2.start();
                    }
                }
            }
        } else {
            bd4Var.M = zc4Var.b;
            bd4Var.a(zc4Var);
        }
        Runnable runnable = zc4Var.m;
        if (runnable != null && bd4Var.J == null) {
            if (bd4Var.isAttachedToWindow() && bd4Var.getHeight() != 0) {
                h24 h24Var = new h24(new boolean[1], runnable, (byte) 15);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                bd4Var.J = ofFloat3;
                ofFloat3.addUpdateListener(new zk(bd4Var, h24Var, (byte) 17));
                bd4Var.J.addListener(new ji2(h24Var, (byte) 23));
                bd4Var.J.setDuration(380L);
                bd4Var.J.setInterpolator(n63.h);
                bd4Var.J.start();
                return;
            }
            runnable.run();
        }
    }

    @Override
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        return TextUtils.equals((String) yfcVar.I, (String) yfcVar2.I);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new bd4(i, nvbVar, context);
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return ((zc4) yfcVar.H).a.equals(((zc4) yfcVar2.H).a);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
