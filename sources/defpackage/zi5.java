package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class zi5 extends gf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ui5 f;
    public String h;
    public int n;
    public final aj5 r;

    public zi5(aj5 aj5Var, Context context) {
        this.r = aj5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (d(ig9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        aj5 aj5Var = this.r;
        if (aj5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            hf9 hf9Var = aj5Var.d;
            if (!isEmpty) {
                lxb.h(nwb.d6, aj5Var.getResourceProvider(), hf9Var);
            } else {
                hf9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            aj5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        ui5 ui5Var = this.f;
        if (ui5Var != null) {
            bm.r(ui5Var);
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
        kbb kbbVar = aj5Var.b;
        if (isEmpty2) {
            kbbVar.setVisibility(8);
            aj5Var.b.e(false, true);
            return;
        }
        int visibility = kbbVar.getVisibility();
        kbb kbbVar2 = aj5Var.b;
        if (visibility != 0) {
            kbbVar2.setVisibility(0);
            aj5Var.b.e(true, false);
        } else {
            kbbVar2.e(true, true);
        }
        ui5 ui5Var2 = new ui5(this, str, (byte) 3);
        this.f = ui5Var2;
        bm.g3(ui5Var2, 300L);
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
    public final void t(ig9 ig9Var, int i) {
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
        bcb bcbVar = (bcb) ig9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        bcbVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        aj5 aj5Var = this.r;
        iwb resourceProvider = aj5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new rr4(nwb.q6, resourceProvider), indexOf, str.length() + indexOf, 0);
            bcbVar.b.setText(spannableString);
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
            spannableString2.setSpan(new rr4(nwb.q6, resourceProvider), length, str.length() + length, 0);
            bcbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = aj5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (aj5Var.d0(aj5Var.w) != null) {
            j = aj5Var.d0(aj5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        bcbVar.b(z3, false);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        bcb bcbVar;
        int i2;
        if (i != 0) {
            int i3 = nwb.B6;
            aj5 aj5Var = this.r;
            zk5 zk5Var = new zk5(this.c, i3, 21, 0, 0, false, false, aj5Var.getResourceProvider());
            if (aj5Var.O) {
                i2 = 2131752077;
            } else {
                i2 = 2131752076;
            }
            zk5Var.setText(kh6.M0(i2, null));
            bcbVar = zk5Var;
        } else {
            bcb bcbVar2 = new bcb(this.c, 3);
            lxb.h(nwb.d6, null, bcbVar2);
            bcbVar = bcbVar2;
        }
        bcbVar.setLayoutParams(new uf9(-1, -2));
        return new ig9(bcbVar);
    }
}
