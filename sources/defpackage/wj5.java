package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class wj5 extends dg9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public sj5 f;
    public String h;
    public int n;
    public final xj5 r;

    public wj5(xj5 xj5Var, Context context) {
        this.r = xj5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (d(fh9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        xj5 xj5Var = this.r;
        if (xj5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            eg9 eg9Var = xj5Var.d;
            if (!isEmpty) {
                gzb.h(eyb.X5, xj5Var.getResourceProvider(), eg9Var);
            } else {
                eg9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            xj5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        sj5 sj5Var = this.f;
        if (sj5Var != null) {
            bm.r(sj5Var);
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
        xcb xcbVar = xj5Var.b;
        if (isEmpty2) {
            xcbVar.setVisibility(8);
            xj5Var.b.e(false, true);
            return;
        }
        int visibility = xcbVar.getVisibility();
        xcb xcbVar2 = xj5Var.b;
        if (visibility != 0) {
            xcbVar2.setVisibility(0);
            xj5Var.b.e(true, false);
        } else {
            xcbVar2.e(true, true);
        }
        sj5 sj5Var2 = new sj5(this, str, (byte) 2);
        this.f = sj5Var2;
        bm.g3(sj5Var2, 300L);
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
    public final void t(fh9 fh9Var, int i) {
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
        odb odbVar = (odb) fh9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        odbVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        xj5 xj5Var = this.r;
        ayb resourceProvider = xj5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new fs4(eyb.k6, resourceProvider), indexOf, str.length() + indexOf, 0);
            odbVar.b.setText(spannableString);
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
            spannableString2.setSpan(new fs4(eyb.k6, resourceProvider), length, str.length() + length, 0);
            odbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = xj5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (xj5Var.e0(xj5Var.w) != null) {
            j = xj5Var.e0(xj5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        odbVar.b(z3, false);
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        odb odbVar;
        int i2;
        if (i != 0) {
            int i3 = eyb.v6;
            xj5 xj5Var = this.r;
            wl5 wl5Var = new wl5(this.c, i3, 21, 0, 0, false, false, xj5Var.getResourceProvider());
            if (xj5Var.O) {
                i2 = 2131752078;
            } else {
                i2 = 2131752077;
            }
            wl5Var.setText(ii6.M0(i2, null));
            odbVar = wl5Var;
        } else {
            odb odbVar2 = new odb(this.c, 3);
            gzb.h(eyb.X5, null, odbVar2);
            odbVar = odbVar2;
        }
        odbVar.setLayoutParams(new rg9(-1, -2));
        return new fh9(odbVar);
    }
}
