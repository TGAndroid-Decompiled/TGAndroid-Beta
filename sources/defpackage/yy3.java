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
public final class yy3 extends df9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final zy3 O;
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
    public final fy3 N = new fy3(this, (byte) 2);

    public yy3(zy3 zy3Var) {
        this.O = zy3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy3.D(java.lang.String):void");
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
    public final void t(zf9 zf9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        TLRPC.StickerSet stickerSet;
        zy3 zy3Var = this.O;
        kz3 kz3Var = zy3Var.s;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new lf9(-1, (int) kz3Var.n1));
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
                    bcb bcbVar = (bcb) view;
                    if (this.J == null) {
                        bcbVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        bcbVar.a(0, str2);
                        return;
                    } else {
                        bcbVar.b(str2, 0, null, indexOf, this.J.length());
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
            oy3 oy3Var = (oy3) view;
            if (document == kz3Var.k1) {
                oy3Var.setSticker(null);
                zo2 zo2Var = oy3Var.a;
                if (zo2Var == null) {
                    ShapeDrawable b0 = jwb.b0(am.M(28.0f), -1);
                    int i6 = jwb.Ef;
                    dxb K = hxb.K(0.12f, i6);
                    hxb.k(oy3Var, b0, K.a, -1, 2, K.d, kz3Var.H0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = zy3Var.getResources().getDrawable(2131231085).mutate();
                    hxb.x(oy3Var, mutate, i6, kz3Var.H0, PorterDuff.Mode.MULTIPLY);
                    zo2Var = new zo2(b0, mutate);
                    int M = am.M(56.0f);
                    int M2 = am.M(56.0f);
                    zo2Var.h = M;
                    zo2Var.n = M2;
                    int M3 = am.M(24.0f);
                    int M4 = am.M(24.0f);
                    zo2Var.e = M3;
                    zo2Var.f = M4;
                    zo2Var.r = true;
                    oy3Var.a = zo2Var;
                }
                oy3Var.setDrawable(zo2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = zy3Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        oy3Var.setSticker(null);
                        if (zy3Var.a == 1) {
                            z2 = true;
                        }
                        oy3Var.a(document, z2);
                        return;
                    }
                    oy3Var.setSticker(null);
                    if (zy3Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (oy3Var.h != longValue) {
                        pm pmVar = oy3Var.d;
                        if (pmVar != null) {
                            pmVar.o(oy3Var);
                        }
                        if (longValue != 0) {
                            oy3Var.b = true;
                            oy3Var.h = longValue;
                            int i8 = oy3Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!ae6.e(i3)) {
                                i5 = 13;
                            }
                            pm m = pm.m(i8, longValue, null, i5);
                            oy3Var.d = m;
                            if (oy3Var.w) {
                                m.b(oy3Var);
                                return;
                            }
                            return;
                        }
                        oy3Var.b = false;
                        oy3Var.h = 0L;
                        oy3Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                oy3Var.a(null, z2);
                oy3Var.setSticker(document);
            }
        } else if (i2 == 3) {
            vy3 vy3Var = (vy3) view;
            int i9 = this.L;
            if (vy3Var.b != i9) {
                vy3Var.b = i9;
                e9a.D(djc.t0, vy3Var.a);
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        iz3 iz3Var;
        boolean z;
        int i2;
        zy3 zy3Var = this.O;
        kz3 kz3Var = zy3Var.s;
        if (i == 0) {
            iz3Var = new View(zy3Var.getContext());
        } else if (i == 1) {
            Context context = zy3Var.getContext();
            int i3 = kz3.y1;
            iz3Var = new bcb(context, true, false, kz3Var.H0, false);
        } else if (i == 3) {
            Context context2 = zy3Var.getContext();
            if (zy3Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            lf0 lf0Var = new lf0(context2);
            frameLayout.a = lf0Var;
            frameLayout.addView(lf0Var, b1f.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747875;
            } else {
                i2 = 2131747811;
            }
            textView.setText(jh6.M0(i2, null));
            frameLayout.addView(textView, b1f.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            iz3Var = frameLayout;
        } else if (i == 4) {
            iz3 iz3Var2 = new iz3(kz3Var, zy3Var.getContext());
            kz3Var.x1.add(iz3Var2);
            iz3Var2.e = new gy3(kz3Var, (byte) 2);
            iz3Var = iz3Var2;
        } else {
            iz3Var = new oy3(zy3Var.getContext(), zy3Var.b);
        }
        return new zf9(iz3Var);
    }
}
