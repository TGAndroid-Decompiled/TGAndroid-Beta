package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xj5 extends fg9 {
    public final Context c;
    public final zj5 d;

    public xj5(zj5 zj5Var, Context context) {
        this.d = zj5Var;
        this.c = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.H;
    }

    @Override
    public final int d(int i) {
        zj5 zj5Var = this.d;
        if ((i < zj5Var.F || i >= zj5Var.G) && i != zj5Var.K) {
            if (i != zj5Var.E && i != zj5Var.I) {
                if (i != zj5Var.y && i != zj5Var.L) {
                    if (i == zj5Var.J) {
                        return 5;
                    }
                    return 0;
                }
                return 1;
            }
            return 4;
        }
        return 0;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        zj5 zj5Var = this.d;
        boolean z2 = zj5Var.O;
        int i5 = hh9Var.f;
        View view = hh9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        wj5 wj5Var = (wj5) view;
                        if (zj5Var.K <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = zj5Var.r;
                        wj5Var.b = z3;
                        yw3 yw3Var = wj5Var.a;
                        vj5 vj5Var = wj5Var.f;
                        yw3Var.removeTextChangedListener(vj5Var);
                        if (tL_messages_stickerSet == null) {
                            yw3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            yw3Var.setText(str);
                            yw3Var.setSelection(str.length());
                        }
                        yw3Var.addTextChangedListener(vj5Var);
                        return;
                    }
                    return;
                } else if (i == zj5Var.I) {
                    ((yl5) view).setText(ki6.M0(2131754427, null));
                    return;
                } else {
                    yl5 yl5Var = (yl5) view;
                    if (z2) {
                        i4 = 2131752089;
                    } else {
                        i4 = 2131752074;
                    }
                    yl5Var.setText(ki6.M0(i4, null));
                    return;
                }
            } else if (i == zj5Var.y) {
                if (z2) {
                    i3 = 2131752088;
                } else {
                    i3 = 2131752073;
                }
                String M0 = ki6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new pj(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((qvb) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        ((qvb) view).setText(M0);
                        return;
                    }
                }
                ((qvb) view).setText(M0);
                return;
            } else if (i == zj5Var.L) {
                ((qvb) view).setText(ki6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        qdb qdbVar = (qdb) view;
        if (i != zj5Var.K) {
            i2 = ((e) zj5Var).currentAccount;
            ArrayList t0 = sy6.d0(i2).t0(zj5Var.f0());
            int i6 = i - zj5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            if (i6 != t0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            qdbVar.d(tL_messages_stickerSet3, z, false);
            qdbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = zj5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (zj5Var.e0(zj5Var.w) != null) {
                j = zj5Var.e0(zj5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            qdbVar.b(z3, false);
            return;
        }
        qdbVar.b(false, false);
        qdbVar.d(zj5Var.r, false, false);
        qdbVar.setDeleteAction(new tg5(this, (byte) 9));
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View qdbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    qdbVar = new yl5(context);
                    izb.h(gyb.X5, null, qdbVar);
                } else {
                    zj5 zj5Var = this.d;
                    wj5 wj5Var = new wj5(zj5Var, context);
                    zj5Var.P = wj5Var;
                    qdbVar = wj5Var;
                }
            } else {
                qdbVar = new qvb(context);
            }
        } else {
            qdbVar = new qdb(context, 3);
            izb.h(gyb.X5, null, qdbVar);
        }
        qdbVar.setLayoutParams(new tg9(-1, -2));
        return new hh9(qdbVar);
    }
}
