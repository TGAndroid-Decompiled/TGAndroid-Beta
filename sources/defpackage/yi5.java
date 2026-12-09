package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yi5 extends gf9 {
    public final Context c;
    public final aj5 d;

    public yi5(aj5 aj5Var, Context context) {
        this.d = aj5Var;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 0) {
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
        aj5 aj5Var = this.d;
        if ((i < aj5Var.F || i >= aj5Var.G) && i != aj5Var.K) {
            if (i != aj5Var.E && i != aj5Var.I) {
                if (i != aj5Var.y && i != aj5Var.L) {
                    if (i == aj5Var.J) {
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
    public final void t(ig9 ig9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        aj5 aj5Var = this.d;
        boolean z2 = aj5Var.O;
        int i5 = ig9Var.f;
        View view = ig9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        xi5 xi5Var = (xi5) view;
                        if (aj5Var.K <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = aj5Var.r;
                        xi5Var.b = z3;
                        jw3 jw3Var = xi5Var.a;
                        wi5 wi5Var = xi5Var.f;
                        jw3Var.removeTextChangedListener(wi5Var);
                        if (tL_messages_stickerSet == null) {
                            jw3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            jw3Var.setText(str);
                            jw3Var.setSelection(str.length());
                        }
                        jw3Var.addTextChangedListener(wi5Var);
                        return;
                    }
                    return;
                } else if (i == aj5Var.I) {
                    ((zk5) view).setText(kh6.M0(2131754427, null));
                    return;
                } else {
                    zk5 zk5Var = (zk5) view;
                    if (z2) {
                        i4 = 2131752088;
                    } else {
                        i4 = 2131752073;
                    }
                    zk5Var.setText(kh6.M0(i4, null));
                    return;
                }
            } else if (i == aj5Var.y) {
                if (z2) {
                    i3 = 2131752087;
                } else {
                    i3 = 2131752072;
                }
                String M0 = kh6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new pj(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((wtb) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        ((wtb) view).setText(M0);
                        return;
                    }
                }
                ((wtb) view).setText(M0);
                return;
            } else if (i == aj5Var.L) {
                ((wtb) view).setText(kh6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        bcb bcbVar = (bcb) view;
        if (i != aj5Var.K) {
            i2 = ((e) aj5Var).currentAccount;
            ArrayList t0 = dy6.d0(i2).t0(aj5Var.e0());
            int i6 = i - aj5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            if (i6 != t0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            bcbVar.d(tL_messages_stickerSet3, z, false);
            bcbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = aj5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (aj5Var.d0(aj5Var.w) != null) {
                j = aj5Var.d0(aj5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            bcbVar.b(z3, false);
            return;
        }
        bcbVar.b(false, false);
        bcbVar.d(aj5Var.r, false, false);
        bcbVar.setDeleteAction(new tf5(this, (byte) 8));
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View bcbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    bcbVar = new zk5(context);
                    lxb.h(nwb.d6, null, bcbVar);
                } else {
                    aj5 aj5Var = this.d;
                    xi5 xi5Var = new xi5(aj5Var, context);
                    aj5Var.P = xi5Var;
                    bcbVar = xi5Var;
                }
            } else {
                bcbVar = new wtb(context);
            }
        } else {
            bcbVar = new bcb(context, 3);
            lxb.h(nwb.d6, null, bcbVar);
        }
        bcbVar.setLayoutParams(new uf9(-1, -2));
        return new ig9(bcbVar);
    }
}
