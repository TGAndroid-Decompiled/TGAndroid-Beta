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
public final class wr extends sc9 {
    public final byte c;
    public final Object d;

    public wr(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(md2 md2Var, int i, boolean z) {
        int i2;
        ArrayList arrayList;
        CharSequence charSequence;
        int lineTop;
        float r;
        s87 s87Var;
        int lineTop2;
        if (md2Var != null) {
            td2 td2Var = md2Var.yb;
            u87 messageObject = md2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    md2Var.V2(true);
                    rq9 rq9Var = messageObject.y2;
                    ArrayList arrayList2 = rq9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) rq9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((jsb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((jsb) arrayList2.get(size)).getY() + md2Var.u0;
                                if (z) {
                                    lineTop2 = a.getLineBottom(lineForOffset);
                                } else {
                                    lineTop2 = a.getLineTop(lineForOffset);
                                }
                                return y + lineTop2;
                            }
                        }
                    }
                } else if (messageObject.d1() == 0) {
                    if (!TextUtils.isEmpty(messageObject.z) && (s87Var = md2Var.p3) != null) {
                        i2 = (int) md2Var.w3;
                        charSequence = messageObject.z;
                        arrayList = s87Var.f;
                    } else {
                        md2Var.V2(true);
                        int i3 = md2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        if (md2Var.v1) {
                            i2 = ep9.v(10.0f, md2Var.W1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            r87 r87Var = (r87) arrayList.get(i4);
                            StaticLayout staticLayout = r87Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = r87Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    r = i2 + ((int) (r87Var.r(arrayList, td2Var) + r87Var.f + r87Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - r87Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    r = lineTop + r87Var.r(arrayList, td2Var) + i2 + r87Var.f;
                                }
                                return (int) r;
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
                return ((bs) obj).f3.size();
            case 1:
                return ((ic0) obj).f3.size() + 1;
            case 2:
                return ((k91) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                w87 w87Var = ((q97) obj).r;
                if (w87Var == null) {
                    return 0;
                }
                return w87Var.f.size();
            default:
                return ((g98) obj).f.size();
        }
    }

    @Override
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                ArrayList arrayList = ((ic0) obj).f3;
                if (i >= arrayList.size()) {
                    return 1L;
                }
                return ((hc0) arrayList.get(i)).a;
            case 2:
                k91 k91Var = (k91) obj;
                return ((k91Var.J - (i / 12)) * 100) + (k91Var.K - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 1:
                if (i < ((ic0) this.d).f3.size()) {
                    return 0;
                }
                return 1;
            case 5:
                return 0;
            default:
                return super.d(i);
        }
    }

    @Override
    public final void t(defpackage.pd9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wr.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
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
                zr zrVar = new zr(context);
                linearLayout.c = zrVar;
                zrVar.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
                linearLayout.addView(zrVar, sye.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(wtb.w0(null, wtb.G6, false));
                linearLayout.addView(textView, sye.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, pl.M(0.5f)));
                paint2.setColor(-1);
                return new pd9(linearLayout);
            case 1:
                ic0 ic0Var = (ic0) obj;
                return new pd9(new jc0(ic0Var.k3, ic0Var.getContext()));
            case 2:
                return new pd9(new h91((k91) obj, viewGroup.getContext()));
            case 3:
                return new pd9(((q72) obj).M);
            case 4:
                return new pd9(new tb((byte) 7, ((l92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                q97 q97Var = (q97) obj;
                w97 w97Var = q97Var.d0;
                o97 o97Var = new o97(this, context2, w97Var.x, q97Var.K, w97Var.G);
                o97Var.setClipChildren(false);
                o97Var.setClipToPadding(false);
                o97Var.setDelegate(new p97(this));
                return new pd9(o97Var);
            default:
                oa6 oa6Var = new oa6(viewGroup.getContext(), null);
                oa6Var.setGravity(17);
                oa6Var.setTypeface(pl.o());
                oa6Var.setTextSize(1, 14.0f);
                oa6Var.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
                oa6Var.setEllipsize(TextUtils.TruncateAt.END);
                oa6Var.setSingleLine();
                oa6Var.setMaxLines(1);
                oa6Var.setLayoutParams(new bd9(-2, pl.M(28.0f)));
                d5f.b(oa6Var, 0.075f, 1.4f);
                return new pd9(oa6Var);
        }
    }

    @Override
    public final void y(pd9 pd9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                q97 q97Var = (q97) this.d;
                k97 k97Var = q97Var.e;
                w97 w97Var = q97Var.d0;
                if (q97Var.r != null && (i = q97Var.a) != 1) {
                    View view = pd9Var.a;
                    if (view instanceof md2) {
                        md2 md2Var = (md2) view;
                        if (i == 0) {
                            p87 c = q97Var.c(md2Var.getMessageObject());
                            if (c == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            md2Var.setDrawSelectionBackground(z);
                            if (c == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            md2Var.o3(true, z2, false);
                            y87 y87Var = w97Var.d;
                            if (!y87Var.i && y87Var.d != null && q97Var.d(md2Var)) {
                                u87 messageObject = md2Var.getMessageObject();
                                y87 y87Var2 = w97Var.d;
                                rv1 rv1Var = y87Var2.d;
                                if (rv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = y87Var2.e) < 0 || y87Var2.f <= i2)) {
                                    String str = rv1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = vq9.f(messageObject, str, rv1Var.o);
                                    }
                                    y87 y87Var3 = w97Var.d;
                                    if (f != null) {
                                        y87Var3.e = f[0];
                                        y87Var3.f = f[1];
                                    } else {
                                        y87Var3.e = 0;
                                        y87Var3.f = Math.min(ah7.s1(w97Var.x).n4.X1.f(), rv1.d(messageObject));
                                    }
                                }
                            }
                            y87 y87Var4 = w97Var.d;
                            if (!y87Var4.i && y87Var4.d != null && y87Var4.e >= 0 && q97Var.d(md2Var) && !k97Var.w()) {
                                y87 y87Var5 = w97Var.d;
                                k97Var.Z(md2Var, y87Var5.e, y87Var5.f);
                                if (q97Var.c0) {
                                    q97Var.M = D(md2Var, w97Var.d.e, false);
                                    q97Var.N = D(md2Var, w97Var.d.f, true);
                                    q97Var.O = true;
                                    q97Var.c0 = false;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        md2Var.setDrawSelectionBackground(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void E(pd9 pd9Var, int i) {
    }

    private final void F(pd9 pd9Var, int i) {
    }
}
