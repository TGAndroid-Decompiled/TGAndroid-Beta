package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xi5 extends xe9 {
    public final Context c;
    public final zi5 d;

    public xi5(zi5 zi5Var, Context context) {
        this.d = zi5Var;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 0) {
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
        zi5 zi5Var = this.d;
        if ((i < zi5Var.F || i >= zi5Var.G) && i != zi5Var.K) {
            if (i != zi5Var.E && i != zi5Var.I) {
                if (i != zi5Var.y && i != zi5Var.L) {
                    if (i == zi5Var.J) {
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
    public final void t(zf9 zf9Var, int i) {
        int i2;
        boolean z;
        long j;
        int i3;
        int i4;
        zi5 zi5Var = this.d;
        boolean z2 = zi5Var.O;
        int i5 = zf9Var.f;
        View view = zf9Var.a;
        boolean z3 = true;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 4) {
                    if (i5 == 5) {
                        wi5 wi5Var = (wi5) view;
                        if (zi5Var.K <= 0) {
                            z3 = false;
                        }
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = zi5Var.r;
                        wi5Var.b = z3;
                        hw3 hw3Var = wi5Var.a;
                        vi5 vi5Var = wi5Var.f;
                        hw3Var.removeTextChangedListener(vi5Var);
                        if (tL_messages_stickerSet == null) {
                            hw3Var.setText("");
                        } else {
                            String str = tL_messages_stickerSet.set.short_name;
                            hw3Var.setText(str);
                            hw3Var.setSelection(str.length());
                        }
                        hw3Var.addTextChangedListener(vi5Var);
                        return;
                    }
                    return;
                } else if (i == zi5Var.I) {
                    ((yk5) view).setText(jh6.M0(2131754427, null));
                    return;
                } else {
                    yk5 yk5Var = (yk5) view;
                    if (z2) {
                        i4 = 2131752089;
                    } else {
                        i4 = 2131752074;
                    }
                    yk5Var.setText(jh6.M0(i4, null));
                    return;
                }
            } else if (i == zi5Var.y) {
                if (z2) {
                    i3 = 2131752088;
                } else {
                    i3 = 2131752073;
                }
                String M0 = jh6.M0(i3, null);
                int indexOf = M0.indexOf("@stickers");
                if (indexOf != -1) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        spannableStringBuilder.setSpan(new oj(this, (byte) 1), indexOf, indexOf + 9, 18);
                        ((rtb) view).setText(spannableStringBuilder);
                        return;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        ((rtb) view).setText(M0);
                        return;
                    }
                }
                ((rtb) view).setText(M0);
                return;
            } else if (i == zi5Var.L) {
                ((rtb) view).setText(jh6.M0(2131754422, null));
                return;
            } else {
                return;
            }
        }
        xbb xbbVar = (xbb) view;
        if (i != zi5Var.K) {
            i2 = ((e) zi5Var).currentAccount;
            ArrayList t0 = rx6.d0(i2).t0(zi5Var.f0());
            int i6 = i - zi5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
            if (i6 != t0.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            xbbVar.d(tL_messages_stickerSet3, z, false);
            xbbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = zi5Var.r;
            if (tL_messages_stickerSet4 != null) {
                j = tL_messages_stickerSet4.set.id;
            } else if (zi5Var.e0(zi5Var.w) != null) {
                j = zi5Var.e0(zi5Var.w).id;
            } else {
                j = 0;
            }
            if (tL_messages_stickerSet2.set.id != j) {
                z3 = false;
            }
            xbbVar.b(z3, false);
            return;
        }
        xbbVar.b(false, false);
        xbbVar.d(zi5Var.r, false, false);
        xbbVar.setDeleteAction(new tf5(this, (byte) 9));
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View xbbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 5) {
                    xbbVar = new yk5(context);
                    hxb.h(jwb.d6, null, xbbVar);
                } else {
                    zi5 zi5Var = this.d;
                    wi5 wi5Var = new wi5(zi5Var, context);
                    zi5Var.P = wi5Var;
                    xbbVar = wi5Var;
                }
            } else {
                xbbVar = new rtb(context);
            }
        } else {
            xbbVar = new xbb(context, 3);
            hxb.h(jwb.d6, null, xbbVar);
        }
        xbbVar.setLayoutParams(new lf9(-1, -2));
        return new zf9(xbbVar);
    }
}
