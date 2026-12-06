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
public final class wy3 extends ie9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final xy3 O;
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
    public final dy3 N = new dy3(this, (byte) 2);

    public wy3(xy3 xy3Var) {
        this.O = xy3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    public final void D(java.lang.String r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wy3.D(java.lang.String):void");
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
    public final void t(ef9 ef9Var, int i) {
        TLRPC.Document document;
        long longValue;
        boolean z;
        String str;
        TLRPC.StickerSet stickerSet;
        xy3 xy3Var = this.O;
        iz3 iz3Var = xy3Var.s;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new qe9(-1, (int) iz3Var.n1));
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
                    kbb kbbVar = (kbb) view;
                    if (this.J == null) {
                        kbbVar.a(0, str2);
                        return;
                    }
                    int indexOf = str2.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        kbbVar.a(0, str2);
                        return;
                    } else {
                        kbbVar.b(str2, 0, null, indexOf, this.J.length());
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
            my3 my3Var = (my3) view;
            if (document == iz3Var.k1) {
                my3Var.setSticker(null);
                uo2 uo2Var = my3Var.a;
                if (uo2Var == null) {
                    ShapeDrawable b0 = svb.b0(ul.M(28.0f), -1);
                    int i6 = svb.Ef;
                    mwb K = qwb.K(0.12f, i6);
                    qwb.k(my3Var, b0, K.a, -1, 2, K.d, iz3Var.H0, PorterDuff.Mode.SRC_IN);
                    Drawable mutate = xy3Var.getResources().getDrawable(2131231085).mutate();
                    qwb.x(my3Var, mutate, i6, iz3Var.H0, PorterDuff.Mode.MULTIPLY);
                    uo2Var = new uo2(b0, mutate);
                    int M = ul.M(56.0f);
                    int M2 = ul.M(56.0f);
                    uo2Var.h = M;
                    uo2Var.n = M2;
                    int M3 = ul.M(24.0f);
                    int M4 = ul.M(24.0f);
                    uo2Var.e = M3;
                    uo2Var.f = M4;
                    uo2Var.r = true;
                    my3Var.a = uo2Var;
                }
                my3Var.setDrawable(uo2Var);
                return;
            }
            ArrayList arrayList3 = this.w;
            if (i >= arrayList3.size()) {
                longValue = 0;
            } else {
                longValue = ((Long) arrayList3.get(i)).longValue();
            }
            if (document != null || longValue != 0) {
                int i7 = xy3Var.a;
                if (i7 == 0) {
                    if (document != null) {
                        my3Var.setSticker(null);
                        if (xy3Var.a == 1) {
                            z2 = true;
                        }
                        my3Var.a(document, z2);
                        return;
                    }
                    my3Var.setSticker(null);
                    if (xy3Var.a == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (my3Var.h != longValue) {
                        jm jmVar = my3Var.d;
                        if (jmVar != null) {
                            jmVar.o(my3Var);
                        }
                        if (longValue != 0) {
                            my3Var.b = true;
                            my3Var.h = longValue;
                            int i8 = my3Var.c;
                            if (!z) {
                                i3 = 16388;
                            }
                            if (!wc6.e(i3)) {
                                i5 = 13;
                            }
                            jm m = jm.m(i8, longValue, null, i5);
                            my3Var.d = m;
                            if (my3Var.w) {
                                m.b(my3Var);
                                return;
                            }
                            return;
                        }
                        my3Var.b = false;
                        my3Var.h = 0L;
                        my3Var.d = null;
                        return;
                    }
                    return;
                }
                if (i7 == 1) {
                    z2 = true;
                }
                my3Var.a(null, z2);
                my3Var.setSticker(document);
            }
        } else if (i2 == 3) {
            ty3 ty3Var = (ty3) view;
            int i9 = this.L;
            if (ty3Var.b != i9) {
                ty3Var.b = i9;
                r8a.D(uic.t0, ty3Var.a);
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        gz3 gz3Var;
        boolean z;
        int i2;
        xy3 xy3Var = this.O;
        iz3 iz3Var = xy3Var.s;
        if (i == 0) {
            gz3Var = new View(xy3Var.getContext());
        } else if (i == 1) {
            Context context = xy3Var.getContext();
            int i3 = iz3.y1;
            gz3Var = new kbb(context, true, false, iz3Var.H0, false);
        } else if (i == 3) {
            Context context2 = xy3Var.getContext();
            if (xy3Var.a == 0) {
                z = true;
            } else {
                z = false;
            }
            ?? frameLayout = new FrameLayout(context2);
            frameLayout.b = -1;
            gf0 gf0Var = new gf0(context2);
            frameLayout.a = gf0Var;
            frameLayout.addView(gf0Var, n0f.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            if (z) {
                i2 = 2131747892;
            } else {
                i2 = 2131747828;
            }
            textView.setText(fg6.M0(i2, null));
            frameLayout.addView(textView, n0f.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            gz3Var = frameLayout;
        } else if (i == 4) {
            gz3 gz3Var2 = new gz3(iz3Var, xy3Var.getContext());
            iz3Var.x1.add(gz3Var2);
            gz3Var2.e = new ey3(iz3Var, (byte) 2);
            gz3Var = gz3Var2;
        } else {
            gz3Var = new my3(xy3Var.getContext(), xy3Var.b);
        }
        return new ef9(gz3Var);
    }
}
