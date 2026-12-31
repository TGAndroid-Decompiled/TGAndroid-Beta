package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.l;
public final class xs extends vb9 {
    public final byte c;
    public final Object d;

    public xs(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(hc2 hc2Var, int i, boolean z) {
        int i2;
        ArrayList arrayList;
        CharSequence charSequence;
        int lineTop;
        float t;
        x77 x77Var;
        int lineTop2;
        if (hc2Var != null) {
            nc2 nc2Var = hc2Var.Vb;
            z77 messageObject = hc2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.z2 != null) {
                    hc2Var.j3(true);
                    fp9 fp9Var = messageObject.z2;
                    ArrayList arrayList2 = fp9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) fp9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((kte) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((kte) arrayList2.get(size)).getY() + hc2Var.x0;
                                if (z) {
                                    lineTop2 = a.getLineBottom(lineForOffset);
                                } else {
                                    lineTop2 = a.getLineTop(lineForOffset);
                                }
                                return y + lineTop2;
                            }
                        }
                    }
                } else if (messageObject.h1() == 0) {
                    if (!TextUtils.isEmpty(messageObject.z) && (x77Var = hc2Var.s3) != null) {
                        i2 = (int) hc2Var.z3;
                        charSequence = messageObject.z;
                        arrayList = x77Var.f;
                    } else {
                        hc2Var.j3(true);
                        int i3 = hc2Var.x0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.C2;
                        if (hc2Var.y1) {
                            i2 = dd8.v(10.0f, hc2Var.Z1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            w77 w77Var = (w77) arrayList.get(i4);
                            StaticLayout staticLayout = w77Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = w77Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    t = i2 + ((int) (w77Var.t(arrayList, nc2Var) + w77Var.f + w77Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - w77Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    t = lineTop + w77Var.t(arrayList, nc2Var) + i2 + w77Var.f;
                                }
                                return (int) t;
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ct) obj).i3.size();
            case 1:
                jkc jkcVar = ((uv) obj).s;
                if (jkcVar == null) {
                    return 0;
                }
                return jkcVar.items.size();
            case 2:
                return ((hd0) obj).i3.size() + 1;
            case 3:
                return ((q91) obj).O;
            case 4:
            case 5:
                return 1;
            case 6:
                b87 b87Var = ((s87) obj).r;
                if (b87Var == null) {
                    return 0;
                }
                return b87Var.f.size();
            default:
                return ((v98) obj).f.size();
        }
    }

    @Override
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 2:
                ArrayList arrayList = ((hd0) obj).i3;
                if (i >= arrayList.size()) {
                    return 1L;
                }
                return ((gd0) arrayList.get(i)).a;
            case 3:
                q91 q91Var = (q91) obj;
                return ((q91Var.M - (i / 12)) * 100) + (q91Var.N - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                ArrayList<wjc> arrayList = ((uv) obj).s.items;
                return !(arrayList.get((arrayList.size() - i) - 1) instanceof jlc) ? 1 : 0;
            case 2:
                if (i >= ((hd0) obj).i3.size()) {
                    return 1;
                }
                return 0;
            case 6:
                return 0;
            default:
                return super.d(i);
        }
    }

    @Override
    public final void t(defpackage.rc9 r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View kwVar;
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                ?? linearLayout = new LinearLayout(context);
                Paint paint = new Paint(1);
                linearLayout.a = paint;
                Paint paint2 = new Paint(1);
                linearLayout.b = paint2;
                linearLayout.setOrientation(1);
                linearLayout.setWillNotDraw(false);
                at atVar = new at(context);
                linearLayout.c = atVar;
                atVar.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
                linearLayout.addView(atVar, g2i.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(ave.v0(null, ave.A6, false));
                linearLayout.addView(textView, g2i.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, pm.M(0.5f)));
                paint2.setColor(-1);
                return new rc9(linearLayout);
            case 1:
                uv uvVar = (uv) obj;
                iy iyVar = uvVar.x;
                l lVar = uvVar.y;
                if (i != 0) {
                    kwVar = new cx(uvVar.getContext(), lVar, iyVar, 2);
                } else {
                    kwVar = new kw(uvVar.getContext(), lVar, iyVar, 2);
                }
                return new rc9(kwVar);
            case 2:
                hd0 hd0Var = (hd0) obj;
                return new rc9(new id0(hd0Var.n3, hd0Var.getContext()));
            case 3:
                return new rc9(new n91((q91) obj, viewGroup.getContext()));
            case 4:
                return new rc9(((k62) obj).P);
            case 5:
                return new rc9(new wb((byte) 8, ((c82) obj).getContext(), this));
            case 6:
                Context context2 = viewGroup.getContext();
                s87 s87Var = (s87) obj;
                y87 y87Var = s87Var.g0;
                r87 r87Var = new r87(this, context2, y87Var.x, s87Var.N, y87Var.J);
                r87Var.setClipChildren(false);
                r87Var.setClipToPadding(false);
                r87Var.setDelegate(new ej4(this, (byte) 18));
                return new rc9(r87Var);
            default:
                aa6 aa6Var = new aa6(viewGroup.getContext(), null);
                aa6Var.setGravity(17);
                aa6Var.setTypeface(pm.o());
                aa6Var.setTextSize(1, 14.0f);
                aa6Var.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
                aa6Var.setEllipsize(TextUtils.TruncateAt.END);
                aa6Var.setSingleLine();
                aa6Var.setMaxLines(1);
                aa6Var.setLayoutParams(new dc9(-2, pm.M(28.0f)));
                u8i.b(aa6Var, 0.075f, 1.4f);
                return new rc9(aa6Var);
        }
    }

    @Override
    public final void y(rc9 rc9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] g;
        switch (this.c) {
            case 6:
                s87 s87Var = (s87) this.d;
                n87 n87Var = s87Var.e;
                y87 y87Var = s87Var.g0;
                if (s87Var.r != null && (i = s87Var.a) != 1) {
                    View view = rc9Var.a;
                    if (view instanceof hc2) {
                        hc2 hc2Var = (hc2) view;
                        if (i == 0) {
                            u77 c = s87Var.c(hc2Var.getMessageObject());
                            if (c == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            hc2Var.setDrawSelectionBackground(z);
                            if (c == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            hc2Var.D3(true, z2, false);
                            d87 d87Var = y87Var.d;
                            if (!d87Var.i && d87Var.d != null && s87Var.d(hc2Var)) {
                                z77 messageObject = hc2Var.getMessageObject();
                                d87 d87Var2 = y87Var.d;
                                nu1 nu1Var = d87Var2.d;
                                if (nu1Var.m && messageObject != null && messageObject.z2 != null && ((i2 = d87Var2.e) < 0 || d87Var2.f <= i2)) {
                                    String str = nu1Var.i;
                                    if (str == null) {
                                        g = null;
                                    } else {
                                        g = kp9.g(messageObject, str, nu1Var.o);
                                    }
                                    d87 d87Var3 = y87Var.d;
                                    if (g != null) {
                                        d87Var3.e = g[0];
                                        d87Var3.f = g[1];
                                    } else {
                                        d87Var3.e = 0;
                                        d87Var3.f = Math.min(gg7.w1(y87Var.x).r4.f2.f(), nu1.d(messageObject));
                                    }
                                }
                            }
                            d87 d87Var4 = y87Var.d;
                            if (!d87Var4.i && d87Var4.d != null && d87Var4.e >= 0 && s87Var.d(hc2Var) && !n87Var.w()) {
                                d87 d87Var5 = y87Var.d;
                                n87Var.a0(hc2Var, d87Var5.e, d87Var5.f);
                                if (s87Var.f0) {
                                    s87Var.P = D(hc2Var, y87Var.d.e, false);
                                    s87Var.Q = D(hc2Var, y87Var.d.f, true);
                                    s87Var.R = true;
                                    s87Var.f0 = false;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        hc2Var.setDrawSelectionBackground(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void E(rc9 rc9Var, int i) {
    }

    private final void F(rc9 rc9Var, int i) {
    }
}
