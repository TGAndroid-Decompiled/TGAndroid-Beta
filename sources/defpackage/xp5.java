package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class xp5 extends to9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ef5 f;
    public String h;
    public int n;
    public final yp5 r;

    public xp5(yp5 yp5Var, Context context) {
        this.r = yp5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (d(vp9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        yp5 yp5Var = this.r;
        if (yp5Var.R) {
            boolean isEmpty = TextUtils.isEmpty(str);
            uo9 uo9Var = yp5Var.d;
            if (!isEmpty) {
                n9c.h(l8c.X5, yp5Var.getResourceProvider(), uo9Var);
            } else {
                uo9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            yp5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        ef5 ef5Var = this.f;
        if (ef5Var != null) {
            cn.r(ef5Var);
            this.f = null;
        }
        this.h = null;
        int b = b();
        if (b > 0) {
            this.d.clear();
            this.e.clear();
            q(0, b);
        }
        boolean isEmpty2 = TextUtils.isEmpty(str);
        omb ombVar = yp5Var.b;
        if (isEmpty2) {
            ombVar.setVisibility(8);
            yp5Var.b.e(false, true);
            return;
        }
        int visibility = ombVar.getVisibility();
        omb ombVar2 = yp5Var.b;
        if (visibility != 0) {
            ombVar2.setVisibility(0);
            yp5Var.b.e(true, false);
        } else {
            ombVar2.e(true, true);
        }
        ef5 ef5Var2 = new ef5(this, str, (byte) 11);
        this.f = ef5Var2;
        cn.h3(ef5Var2, 300L);
    }

    @Override
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty());
    }

    @Override
    public final long c(int i) {
        ArrayList arrayList;
        if (d(i) == 0) {
            if (i > this.d.size()) {
                arrayList = this.e;
            } else {
                arrayList = this.d;
            }
            if (i > this.d.size()) {
                i = (i - this.d.size()) - 1;
            }
            return ((TLRPC.TL_messages_stickerSet) arrayList.get(i)).set.id;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        if (this.d.size() == i) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        ArrayList arrayList;
        boolean z2;
        String str;
        long j;
        String str2;
        if (d(i) != 0) {
            return;
        }
        boolean z3 = true;
        if (i > this.d.size()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            arrayList = this.e;
            i = (i - this.d.size()) - 1;
        } else {
            arrayList = this.d;
        }
        gnb gnbVar = (gnb) vp9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        gnbVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        yp5 yp5Var = this.r;
        h8c resourceProvider = yp5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new fx4(l8c.k6, resourceProvider), indexOf, str.length() + indexOf, 0);
            gnbVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(str);
        if (indexOf2 != -1) {
            if (stickerSet.emojis) {
                str2 = "t.me/addemoji/";
            } else {
                str2 = "t.me/addstickers/";
            }
            int length = str2.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str2 + stickerSet.short_name);
            spannableString2.setSpan(new fx4(l8c.k6, resourceProvider), length, str.length() + length, 0);
            gnbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = yp5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (yp5Var.k0(yp5Var.w) != null) {
            j = yp5Var.k0(yp5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        gnbVar.b(z3, false);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        gnb gnbVar;
        int i2;
        if (i != 0) {
            int i3 = l8c.v6;
            yp5 yp5Var = this.r;
            xr5 xr5Var = new xr5(this.c, i3, 21, 0, 0, false, false, yp5Var.getResourceProvider());
            if (yp5Var.R) {
                i2 = 2131752042;
            } else {
                i2 = 2131752041;
            }
            xr5Var.setText(xo6.M0(i2, null));
            gnbVar = xr5Var;
        } else {
            gnb gnbVar2 = new gnb(this.c, 3);
            n9c.h(l8c.X5, null, gnbVar2);
            gnbVar = gnbVar2;
        }
        gnbVar.setLayoutParams(new hp9(-1, -2));
        return new vp9(gnbVar);
    }
}
