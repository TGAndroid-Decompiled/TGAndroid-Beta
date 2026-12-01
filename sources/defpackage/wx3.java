package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class wx3 extends yb9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final xx3 O;
    public int c;
    public boolean x;
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public int y = 0;
    public final SparseIntArray E = new SparseIntArray();
    public final HashSet M = new HashSet();
    public final zw3 N = new zw3(this, (byte) 3);

    public wx3(xx3 xx3Var) {
        this.O = xx3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx3.D(java.lang.String):void");
    }

    @Override
    public final int b() {
        return this.y;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.x && i == this.y - 1) {
            return 3;
        }
        if (this.E.get(i, -1) >= 0) {
            return 1;
        }
        if (i >= 0) {
            ArrayList arrayList = this.s;
            if (i < arrayList.size() && arrayList.get(i) == this.O.s.j1) {
                return 4;
            }
            return 2;
        }
        return 2;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        TLRPC.StickerSet stickerSet;
        xx3 xx3Var = this.O;
        iy3 iy3Var = xx3Var.s;
        int i2 = vc9Var.f;
        View view = vc9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new hc9(-1, (int) iy3Var.n1));
            return;
        }
        boolean z2 = false;
        int i3 = 1;
        if (i2 == 1) {
            int i4 = this.E.get(i);
            if (i4 >= 0) {
                ArrayList arrayList = this.n;
                if (i4 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                    if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null) {
                        str = stickerSet.title;
                    } else {
                        str = "";
                    }
                    String str2 = str;
                    r8b r8bVar = (r8b) view;
                    if (this.J == null) {
                        r8bVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        r8bVar.a(0, str2);
                        return;
                    } else {
                        r8bVar.b(str2, 0, null, indexOf, this.J.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        int i5 = 3;
        if (i2 == 2) {
            ArrayList arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                document = null;
            } else {
                document = (TLRPC.Document) arrayList2.get(i);
            }
            mx3 mx3Var = (mx3) view;
            if (document == iy3Var.k1) {
                mx3Var.setSticker(null);
                co2 co2Var = mx3Var.a;
                if (co2Var == null) {
                    ShapeDrawable b0 = zsb.b0(gl.M(28.0f), -1);
                    int i6 = zsb.Ef;
                    ttb K = xtb.K(0.12f, i6);
                    xtb.k(mx3Var, b0, K.a, -1, 2, K.d, iy3Var.H0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = xx3Var.getResources().getDrawable(2131231085).mutate();
                    xtb.x(mx3Var, mutate, i6, iy3Var.H0, PorterDuff.Mode.MULTIPLY);
                    co2Var = new co2(b0, mutate);
                    int M = gl.M(56.0f);
                    int M2 = gl.M(56.0f);
                    co2Var.h = M;
                    co2Var.n = M2;
                    int M3 = gl.M(24.0f);
                    int M4 = gl.M(24.0f);
                    co2Var.e = M3;
                    co2Var.f = M4;
                    co2Var.r = true;
                    mx3Var.a = co2Var;
                }
                mx3Var.setDrawable(co2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = xx3Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        mx3Var.setSticker(null);
                        if (xx3Var.a == 1) {
                            z2 = true;
                        }
                        mx3Var.a(document, z2);
                        return;
                    }
                    mx3Var.setSticker(null);
                    if (xx3Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mx3Var.h != longValue) {
                        vl vlVar = mx3Var.d;
                        if (vlVar != null) {
                            vlVar.o(mx3Var);
                        }
                        if (longValue != 0) {
                            mx3Var.b = true;
                            mx3Var.h = longValue;
                            int i8 = mx3Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!mb6.e(i3)) {
                                i5 = 13;
                            }
                            vl m = vl.m(i8, longValue, null, i5);
                            mx3Var.d = m;
                            if (mx3Var.w) {
                                m.b(mx3Var);
                                return;
                            }
                            return;
                        }
                        mx3Var.b = false;
                        mx3Var.h = 0L;
                        mx3Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                mx3Var.a(null, z2);
                mx3Var.setSticker(document);
            }
        } else if (i2 == 3) {
            tx3 tx3Var = (tx3) view;
            int i9 = this.L;
            if (tx3Var.b != i9) {
                tx3Var.b = i9;
                e6a.D(yfc.t0, tx3Var.a);
            }
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        gy3 gy3Var;
        boolean z;
        int i2;
        xx3 xx3Var = this.O;
        iy3 iy3Var = xx3Var.s;
        if (i == 0) {
            gy3Var = new View(xx3Var.getContext());
        } else if (i == 1) {
            Context context = xx3Var.getContext();
            int i3 = iy3.y1;
            gy3Var = new r8b(context, true, false, iy3Var.H0, false);
        } else if (i == 3) {
            Context context2 = xx3Var.getContext();
            if (xx3Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            ne0 ne0Var = new ne0(context2);
            frameLayout.a = ne0Var;
            frameLayout.addView(ne0Var, rxe.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747936;
            } else {
                i2 = 2131747872;
            }
            textView.setText(ue6.M0(i2, null));
            frameLayout.addView(textView, rxe.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            gy3Var = frameLayout;
        } else if (i == 4) {
            gy3 gy3Var2 = new gy3(iy3Var, xx3Var.getContext());
            iy3Var.x1.add(gy3Var2);
            gy3Var2.e = new ex3(iy3Var, (byte) 2);
            gy3Var = gy3Var2;
        } else {
            gy3Var = new mx3(xx3Var.getContext(), xx3Var.b);
        }
        return new vc9(gy3Var);
    }
}
