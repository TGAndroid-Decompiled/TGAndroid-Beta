package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class vx1 implements bk, s56, lhc {
    public final Object a;
    public final boolean b;
    public final ov7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public vx1(gw1 gw1Var, bb7 bb7Var, rga rgaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = rgaVar;
        this.b = z;
        this.d = bb7Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = gw1Var;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        xa7 xa7Var = (xa7) this.f;
        int i3 = ChatActivityEnterView.U7;
        chatActivityEnterView.e(document, str, this.e, xa7Var, this.b, z, i, i2);
    }

    @Override
    public final void a(String str) {
        boolean z;
        TLRPC.Chat chat;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        pu puVar = (pu) this.f;
        RectF rectF = ProfileActivity.s7;
        ((String[]) this.d)[0] = str;
        if (str != null && ((!str.equals(str2) || str.equals("und")) && ((this.b && !zm9.d0().contains(str)) || ((chat = profileActivity.F2) != null && ((chat.has_link || bf2.t0(chat)) && ("uk".equals(str) || "ru".equals(str))))))) {
            z = true;
        } else {
            z = false;
        }
        zArr[0] = z;
        puVar.run();
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((rga) this.c).m0(this.b, (bb7) this.d, (TL_keyboard.KeyboardButtonProto) this.a, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.e, (gw1) this.f);
    }

    public vx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, xa7 xa7Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = xa7Var;
        this.b = z;
    }

    public vx1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, pu puVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = puVar;
    }
}
