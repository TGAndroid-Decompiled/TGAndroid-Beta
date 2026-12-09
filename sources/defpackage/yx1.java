package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class yx1 implements bk, w46, rfc {
    public final Object a;
    public final boolean b;
    public final zu7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public yx1(kw1 kw1Var, pa7 pa7Var, qfa qfaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = qfaVar;
        this.b = z;
        this.d = pa7Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = kw1Var;
    }

    @Override
    public final void A(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        la7 la7Var = (la7) this.f;
        int i3 = ChatActivityEnterView.W7;
        chatActivityEnterView.e(document, str, this.e, la7Var, this.b, z, i, i2);
    }

    @Override
    public final void a(String str) {
        boolean z;
        TLRPC.Chat chat;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        ou ouVar = (ou) this.f;
        RectF rectF = ProfileActivity.s7;
        ((String[]) this.d)[0] = str;
        if (str != null && ((!str.equals(str2) || str.equals("und")) && ((this.b && !am9.c0().contains(str)) || ((chat = profileActivity.F2) != null && ((chat.has_link || we2.t0(chat)) && ("uk".equals(str) || "ru".equals(str))))))) {
            z = true;
        } else {
            z = false;
        }
        zArr[0] = z;
        ouVar.run();
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((qfa) this.c).m0(this.b, (pa7) this.d, (TL_keyboard.KeyboardButtonProto) this.a, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.e, (kw1) this.f);
    }

    public yx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, la7 la7Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = la7Var;
        this.b = z;
    }

    public yx1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, ou ouVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = ouVar;
    }
}
