package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wp5 extends to9 {
    public final Context c;
    public final yp5 d;

    public wp5(yp5 yp5Var, Context context) {
        this.d = yp5Var;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.K;
    }

    @Override
    public final int d(int i) {
        yp5 yp5Var = this.d;
        if ((i < yp5Var.I || i >= yp5Var.J) && i != yp5Var.N) {
            if (i != yp5Var.H && i != yp5Var.L) {
                if (i != yp5Var.y && i != yp5Var.O) {
                    if (i == yp5Var.M) {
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
    public final void t(vp9 vp9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        yp5 yp5Var = this.d;
        boolean z2 = yp5Var.R;
        int i5 = vp9Var.f;
        View view = vp9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        vp5 vp5Var = (vp5) view;
                        if (yp5Var.N <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = yp5Var.r;
                        vp5Var.b = z3;
                        t04 t04Var = vp5Var.a;
                        up5 up5Var = vp5Var.f;
                        t04Var.removeTextChangedListener(up5Var);
                        if (tL_messages_stickerSet == null) {
                            t04Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            t04Var.setText(str);
                            t04Var.setSelection(str.length());
                        }
                        t04Var.addTextChangedListener(up5Var);
                        return;
                    }
                    return;
                } else if (i == yp5Var.L) {
                    ((xr5) view).setText(xo6.M0(2131754427, null));
                    return;
                } else {
                    xr5 xr5Var = (xr5) view;
                    if (z2) {
                        i4 = 2131752053;
                    } else {
                        i4 = 2131752038;
                    }
                    xr5Var.setText(xo6.M0(i4, null));
                    return;
                }
            } else if (i == yp5Var.y) {
                if (z2) {
                    i3 = 2131752052;
                } else {
                    i3 = 2131752037;
                }
                String M0 = xo6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new qk(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((s5c) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        ((s5c) view).setText(M0);
                        return;
                    }
                }
                ((s5c) view).setText(M0);
                return;
            } else if (i == yp5Var.O) {
                ((s5c) view).setText(xo6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        gnb gnbVar = (gnb) view;
        if (i != yp5Var.N) {
            i2 = ((e) yp5Var).currentAccount;
            ArrayList u0 = x57.e0(i2).u0(yp5Var.l0());
            int i6 = i - yp5Var.I;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
            if (i6 != u0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            gnbVar.d(tL_messages_stickerSet3, z, false);
            gnbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = yp5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (yp5Var.k0(yp5Var.w) != null) {
                j = yp5Var.k0(yp5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            gnbVar.b(z3, false);
            return;
        }
        gnbVar.b(false, false);
        gnbVar.d(yp5Var.r, false, false);
        gnbVar.setDeleteAction(new e95(this, (byte) 11));
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View gnbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    gnbVar = new xr5(context);
                    n9c.h(l8c.X5, null, gnbVar);
                } else {
                    yp5 yp5Var = this.d;
                    vp5 vp5Var = new vp5(yp5Var, context);
                    yp5Var.S = vp5Var;
                    gnbVar = vp5Var;
                }
            } else {
                gnbVar = new s5c(context);
            }
        } else {
            gnbVar = new gnb(context, 3);
            n9c.h(l8c.X5, null, gnbVar);
        }
        gnbVar.setLayoutParams(new hp9(-1, -2));
        return new vp9(gnbVar);
    }
}
