package defpackage;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import java.util.ArrayList;
import java.util.Locale;
public final class zs7 extends at7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final bc8 g;
    public String h;
    public Boolean i;

    public zs7() {
        ?? obj = new Object();
        obj.a = "";
        obj.b = null;
        obj.c = null;
        obj.d = null;
        obj.e = false;
        obj.f = false;
        this.g = obj;
    }

    @Override
    public final void a(Bundle bundle) {
        super.a(bundle);
        bc8 bc8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", bc8Var.a);
        bundle.putBundle("android.messagingStyleUser", bc8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", ys7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", ys7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    @Override
    public final void b(defpackage.o41 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs7.b(o41):void");
    }

    @Override
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(ys7 ys7Var) {
        qi0 qi0Var;
        String str = qi0.b;
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            qi0Var = qi0.e;
        } else {
            qi0Var = qi0.d;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = ys7Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = qi0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = ys7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) qi0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public zs7(bc8 bc8Var) {
        if (!TextUtils.isEmpty(bc8Var.a)) {
            this.g = bc8Var;
        } else {
            of6.i("User's name must not be empty.");
            throw null;
        }
    }
}
