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
public final class zw3 extends xa9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final ax3 O;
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
    public final xw3 N = new xw3(this, (byte) 0);

    public zw3(ax3 ax3Var) {
        this.O = ax3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw3.D(java.lang.String):void");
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
    public final void t(ub9 ub9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        TLRPC.StickerSet stickerSet;
        ax3 ax3Var = this.O;
        lx3 lx3Var = ax3Var.s;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new gb9(-1, (int) lx3Var.r1));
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
                    p7b p7bVar = (p7b) view;
                    if (this.J == null) {
                        p7bVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        p7bVar.a(0, str2);
                        return;
                    } else {
                        p7bVar.b(str2, 0, null, indexOf, this.J.length());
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
            ow3 ow3Var = (ow3) view;
            if (document == lx3Var.o1) {
                ow3Var.setSticker(null);
                jn2 jn2Var = ow3Var.a;
                if (jn2Var == null) {
                    ShapeDrawable b0 = xrb.b0(hl.M(28.0f), -1);
                    int i6 = xrb.Ef;
                    rsb K = vsb.K(0.12f, i6);
                    vsb.k(ow3Var, b0, K.a, -1, 2, K.d, lx3Var.J0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = ax3Var.getResources().getDrawable(2131231085).mutate();
                    vsb.x(ow3Var, mutate, i6, lx3Var.J0, PorterDuff.Mode.MULTIPLY);
                    jn2Var = new jn2(b0, mutate);
                    int M = hl.M(56.0f);
                    int M2 = hl.M(56.0f);
                    jn2Var.h = M;
                    jn2Var.n = M2;
                    int M3 = hl.M(24.0f);
                    int M4 = hl.M(24.0f);
                    jn2Var.e = M3;
                    jn2Var.f = M4;
                    jn2Var.r = true;
                    ow3Var.a = jn2Var;
                }
                ow3Var.setDrawable(jn2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = ax3Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        ow3Var.setSticker(null);
                        if (ax3Var.a == 1) {
                            z2 = true;
                        }
                        ow3Var.a(document, z2);
                        return;
                    }
                    ow3Var.setSticker(null);
                    if (ax3Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ow3Var.h != longValue) {
                        wl wlVar = ow3Var.d;
                        if (wlVar != null) {
                            wlVar.o(ow3Var);
                        }
                        if (longValue != 0) {
                            ow3Var.b = true;
                            ow3Var.h = longValue;
                            int i8 = ow3Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!oa6.e(i3)) {
                                i5 = 13;
                            }
                            wl m = wl.m(i8, longValue, null, i5);
                            ow3Var.d = m;
                            if (ow3Var.w) {
                                m.b(ow3Var);
                                return;
                            }
                            return;
                        }
                        ow3Var.b = false;
                        ow3Var.h = 0L;
                        ow3Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                ow3Var.a(null, z2);
                ow3Var.setSticker(document);
            }
        } else if (i2 == 3) {
            vw3 vw3Var = (vw3) view;
            int i9 = this.L;
            if (vw3Var.b != i9) {
                vw3Var.b = i9;
                f5a.D(wec.t0, vw3Var.a);
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        jx3 jx3Var;
        boolean z;
        int i2;
        ax3 ax3Var = this.O;
        lx3 lx3Var = ax3Var.s;
        if (i == 0) {
            jx3Var = new View(ax3Var.getContext());
        } else if (i == 1) {
            Context context = ax3Var.getContext();
            int i3 = lx3.C1;
            jx3Var = new p7b(context, true, false, lx3Var.J0, false);
        } else if (i == 3) {
            Context context2 = ax3Var.getContext();
            if (ax3Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            de0 de0Var = new de0(context2);
            frameLayout.a = de0Var;
            frameLayout.addView(de0Var, rwe.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747936;
            } else {
                i2 = 2131747872;
            }
            textView.setText(xd6.M0(i2, null));
            frameLayout.addView(textView, rwe.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            jx3Var = frameLayout;
        } else if (i == 4) {
            jx3 jx3Var2 = new jx3(lx3Var, ax3Var.getContext());
            lx3Var.B1.add(jx3Var2);
            jx3Var2.e = new gw3(lx3Var, (byte) 2);
            jx3Var = jx3Var2;
        } else {
            jx3Var = new ow3(ax3Var.getContext(), ax3Var.b);
        }
        return new ub9(jx3Var);
    }
}
