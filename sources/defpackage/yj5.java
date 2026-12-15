package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class yj5 extends fg9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public uj5 f;
    public String h;
    public int n;
    public final zj5 r;

    public yj5(zj5 zj5Var, Context context) {
        this.r = zj5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        if (d(hh9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        zj5 zj5Var = this.r;
        if (zj5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            gg9 gg9Var = zj5Var.d;
            if (!isEmpty) {
                izb.h(gyb.X5, zj5Var.getResourceProvider(), gg9Var);
            } else {
                gg9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            zj5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        uj5 uj5Var = this.f;
        if (uj5Var != null) {
            bm.r(uj5Var);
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
        zcb zcbVar = zj5Var.b;
        if (isEmpty2) {
            zcbVar.setVisibility(8);
            zj5Var.b.e(false, true);
            return;
        }
        int visibility = zcbVar.getVisibility();
        zcb zcbVar2 = zj5Var.b;
        if (visibility != 0) {
            zcbVar2.setVisibility(0);
            zj5Var.b.e(true, false);
        } else {
            zcbVar2.e(true, true);
        }
        uj5 uj5Var2 = new uj5(this, str, (byte) 2);
        this.f = uj5Var2;
        bm.g3(uj5Var2, 300L);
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
    public final void t(hh9 hh9Var, int i) {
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
        qdb qdbVar = (qdb) hh9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        qdbVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        zj5 zj5Var = this.r;
        cyb resourceProvider = zj5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new fs4(gyb.k6, resourceProvider), indexOf, str.length() + indexOf, 0);
            qdbVar.b.setText(spannableString);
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
            spannableString2.setSpan(new fs4(gyb.k6, resourceProvider), length, str.length() + length, 0);
            qdbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = zj5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (zj5Var.e0(zj5Var.w) != null) {
            j = zj5Var.e0(zj5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        qdbVar.b(z3, false);
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        qdb qdbVar;
        int i2;
        if (i != 0) {
            int i3 = gyb.v6;
            zj5 zj5Var = this.r;
            yl5 yl5Var = new yl5(this.c, i3, 21, 0, 0, false, false, zj5Var.getResourceProvider());
            if (zj5Var.O) {
                i2 = 2131752078;
            } else {
                i2 = 2131752077;
            }
            yl5Var.setText(ki6.M0(i2, null));
            qdbVar = yl5Var;
        } else {
            qdb qdbVar2 = new qdb(this.c, 3);
            izb.h(gyb.X5, null, qdbVar2);
            qdbVar = qdbVar2;
        }
        qdbVar.setLayoutParams(new tg9(-1, -2));
        return new hh9(qdbVar);
    }
}
