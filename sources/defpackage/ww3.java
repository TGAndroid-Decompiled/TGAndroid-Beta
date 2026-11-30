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
public final class ww3 extends r99 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final xw3 O;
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
    public final uw3 N = new uw3(this, (byte) 0);

    public ww3(xw3 xw3Var) {
        this.O = xw3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ww3.D(java.lang.String):void");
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
            if (i < arrayList.size() && arrayList.get(i) == this.O.s.n1) {
                return 4;
            }
            return 2;
        }
        return 2;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        TLRPC.StickerSet stickerSet;
        xw3 xw3Var = this.O;
        ix3 ix3Var = xw3Var.s;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new z99(-1, (int) ix3Var.r1));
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
                    j6b j6bVar = (j6b) view;
                    if (this.J == null) {
                        j6bVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        j6bVar.a(0, str2);
                        return;
                    } else {
                        j6bVar.b(str2, 0, null, indexOf, this.J.length());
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
            lw3 lw3Var = (lw3) view;
            if (document == ix3Var.o1) {
                lw3Var.setSticker(null);
                in2 in2Var = lw3Var.a;
                if (in2Var == null) {
                    ShapeDrawable b0 = pqb.b0(gl.M(28.0f), -1);
                    int i6 = pqb.Ef;
                    jrb K = nrb.K(0.12f, i6);
                    nrb.k(lw3Var, b0, K.a, -1, 2, K.d, ix3Var.J0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = xw3Var.getResources().getDrawable(2131231085).mutate();
                    nrb.x(lw3Var, mutate, i6, ix3Var.J0, PorterDuff.Mode.MULTIPLY);
                    in2Var = new in2(b0, mutate);
                    int M = gl.M(56.0f);
                    int M2 = gl.M(56.0f);
                    in2Var.h = M;
                    in2Var.n = M2;
                    int M3 = gl.M(24.0f);
                    int M4 = gl.M(24.0f);
                    in2Var.e = M3;
                    in2Var.f = M4;
                    in2Var.r = true;
                    lw3Var.a = in2Var;
                }
                lw3Var.setDrawable(in2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = xw3Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        lw3Var.setSticker(null);
                        if (xw3Var.a == 1) {
                            z2 = true;
                        }
                        lw3Var.a(document, z2);
                        return;
                    }
                    lw3Var.setSticker(null);
                    if (xw3Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (lw3Var.h != longValue) {
                        vl vlVar = lw3Var.d;
                        if (vlVar != null) {
                            vlVar.o(lw3Var);
                        }
                        if (longValue != 0) {
                            lw3Var.b = true;
                            lw3Var.h = longValue;
                            int i8 = lw3Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!l96.e(i3)) {
                                i5 = 13;
                            }
                            vl m = vl.m(i8, longValue, null, i5);
                            lw3Var.d = m;
                            if (lw3Var.w) {
                                m.b(lw3Var);
                                return;
                            }
                            return;
                        }
                        lw3Var.b = false;
                        lw3Var.h = 0L;
                        lw3Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                lw3Var.a(null, z2);
                lw3Var.setSticker(document);
            }
        } else if (i2 == 3) {
            sw3 sw3Var = (sw3) view;
            int i9 = this.L;
            if (sw3Var.b != i9) {
                sw3Var.b = i9;
                y3a.D(pdc.t0, sw3Var.a);
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        gx3 gx3Var;
        boolean z;
        int i2;
        xw3 xw3Var = this.O;
        ix3 ix3Var = xw3Var.s;
        if (i == 0) {
            gx3Var = new View(xw3Var.getContext());
        } else if (i == 1) {
            Context context = xw3Var.getContext();
            int i3 = ix3.C1;
            gx3Var = new j6b(context, true, false, ix3Var.J0, false);
        } else if (i == 3) {
            Context context2 = xw3Var.getContext();
            if (xw3Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            de0 de0Var = new de0(context2);
            frameLayout.a = de0Var;
            frameLayout.addView(de0Var, que.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747936;
            } else {
                i2 = 2131747872;
            }
            textView.setText(sc6.M0(i2, null));
            frameLayout.addView(textView, que.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            gx3Var = frameLayout;
        } else if (i == 4) {
            gx3 gx3Var2 = new gx3(ix3Var, xw3Var.getContext());
            ix3Var.B1.add(gx3Var2);
            gx3Var2.e = new dw3(ix3Var, (byte) 2);
            gx3Var = gx3Var2;
        } else {
            gx3Var = new lw3(xw3Var.getContext(), xw3Var.b);
        }
        return new na9(gx3Var);
    }
}
