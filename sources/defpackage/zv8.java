package defpackage;

import android.graphics.RectF;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class zv8 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public zv8(boolean[] zArr, pv0 pv0Var, rzc rzcVar) {
        this.a = (byte) 14;
        this.b = zArr;
        this.d = pv0Var;
        this.c = rzcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        xa7 xa7Var = null;
        r1 = null;
        r1 = null;
        dm1 dm1Var = null;
        xa7Var = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                nm.h3(new ml7((aw8) this.b, tLObject, (rzc) this.c, (gqb) this.d, tL_error, (byte) 11));
                return;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                nm.h3(new t47(privacySettingsActivity, (ze) this.c, tLObject, (kmd) this.d, (byte) 27));
                return;
            case 2:
                iz8 iz8Var = (iz8) this.d;
                RectF rectF = ProfileActivity.o7;
                nm.h3(new ml7((ProfileActivity) this.b, tLObject, (g1d) this.c, iz8Var, tL_error, (byte) 13));
                return;
            case 3:
                qzc qzcVar = (qzc) this.d;
                RectF rectF2 = ProfileActivity.o7;
                nm.h3(new ml7((ProfileActivity) this.b, tLObject, (String) this.c, qzcVar, tL_error, (byte) 14));
                return;
            case 4:
                gqb gqbVar = (gqb) this.d;
                RectF rectF3 = ProfileActivity.o7;
                nm.h3(new ml7((ProfileActivity) this.b, tLObject, (rzc) this.c, gqbVar, tL_error, (byte) 15));
                return;
            case 5:
                nm.h3(new xx8((qz8) this.b, tLObject, (b6f) this.c, (TLRPC.Photo) this.d, (byte) 3));
                return;
            case 6:
                nm.h3(new ml7((q99) this.b, tLObject, (ArrayList) this.c, (a3e) this.d, tL_error, (byte) 18));
                return;
            case 7:
                nm.h3(new ml7((daa) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (qzc) this.d, (byte) 21));
                return;
            case 8:
                nm.h3(new ml7((dda) this.b, tLObject, (o8c) this.c, tL_error, (r4e) this.d, (byte) 23));
                return;
            case 9:
                nm.h3(new xx8((uv7) ((vfa) this.b), tLObject, (Object) ((hfa) this.c), (String) this.d, (byte) 16));
                return;
            case 10:
                vfa vfaVar = (vfa) this.b;
                e eVar = (e) this.c;
                cxd cxdVar = (cxd) this.d;
                if (tL_error == null) {
                    vfaVar.getMessagesController().f4((ezc) tLObject, false);
                    return;
                } else {
                    nm.h3(new dfa(vfaVar, tL_error, eVar, cxdVar, (byte) 1));
                    return;
                }
            case 11:
                nm.h3(new aea((vfa) this.b, (String) this.c, (List) this.d, (byte) 1));
                return;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                nm.h3(new xx8(sessionsActivity, (ze) this.c, tL_error, (aqb) this.d, (byte) 20));
                return;
            case 13:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                sessionsActivity2.getClass();
                nm.h3(new xx8(sessionsActivity2, (ze) this.c, tL_error, (e2d) this.d, (byte) 19));
                return;
            case 14:
                nm.h3(new xx8(tLObject, (boolean[]) this.b, (pv0) this.d, (rzc) this.c, (byte) 23));
                return;
            case 15:
                Utilities.d.b(new ml7((gta) this.b, tLObject, tL_error, (HashSet) this.c, (xna) this.d, (byte) 27));
                return;
            case 16:
                c3b c3bVar = (c3b) this.b;
                d21 d21Var = (d21) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (tLObject instanceof ezc) {
                    gj7.w1(c3bVar.a).f4((ezc) tLObject, false);
                    nm.h3(new xna(c3bVar, d21Var, tL_starGiftUnique, (byte) 12));
                    return;
                } else if (tL_error != null) {
                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                        nm.h3(new eoa(c3bVar, d21Var, Long.parseLong(tL_error.text.substring(26)), (byte) 1));
                        return;
                    } else {
                        nm.h3(new xna(c3bVar, d21Var, tL_error, (byte) 13));
                        return;
                    }
                } else {
                    return;
                }
            case 17:
                c3b c3bVar2 = (c3b) this.b;
                cec cecVar = (cec) this.c;
                ze zeVar = (ze) this.d;
                if (tLObject instanceof pcd) {
                    pcd pcdVar = (pcd) tLObject;
                    gj7.w1(c3bVar2.a).q4(pcdVar.users, false);
                    gj7.w1(c3bVar2.a).j4(pcdVar.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < pcdVar.messages.size()) {
                            TLRPC.Message message = pcdVar.messages.get(i);
                            if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.id == cecVar.upgrade_msg_id) {
                                xa7Var = new xa7(c3bVar2.a, message, false, false);
                                xa7Var.a6();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (xa7Var != null) {
                    nm.h3(new xna(c3bVar2, zeVar, xa7Var, (byte) 17));
                    return;
                } else {
                    nm.h3(new ce(zeVar, (byte) 7));
                    return;
                }
            case 18:
                nm.h3(new xx8((uv7) ((c3b) this.b), tLObject, (Object) ((TL_wallet.nftItem) this.c), (String) this.d, (byte) 28));
                return;
            case 19:
                nm.h3(new ml7((o5b) this.b, tL_error, (jg2) this.c, tLObject, (z4c) this.d, (byte) 29));
                return;
            case 20:
                nm.h3(new n4b((o5b) this.b, tL_error, (w7f) this.c, tLObject, (z4c) this.d));
                return;
            case 21:
                nm.h3(new ml7((o5b) this.b, tL_error, (a15) this.c, tLObject, (z4c) this.d, (byte) 28));
                return;
            case 22:
                l9b l9bVar = (l9b) this.b;
                String str = (String) this.c;
                uy uyVar = (uy) this.d;
                if (tLObject instanceof hrc) {
                    try {
                        JSONObject jSONObject = new JSONObject(((hrc) tLObject).json.data);
                        m9b m9bVar = l9bVar.r;
                        byte b = m9bVar.i;
                        if (m9bVar != l9bVar.x.x) {
                            z = false;
                        }
                        dm1Var = z9b.n0(jSONObject, b, z);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof jrc) {
                    Toast.makeText(l9bVar.getContext(), ((jrc) tLObject).error, 1).show();
                }
                nm.h3(new k0b(l9bVar, dm1Var, str, uyVar, (byte) 4));
                return;
            case 23:
                nm.h3(new n4b((tcb) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d));
                return;
            case 24:
                nm.h3(new n4b((xhb) this.b, (ze) this.c, tLObject, (d8e) this.d, tL_error, (byte) 7));
                return;
            case 25:
                nm.h3(new n4b((anb) this.b, tLObject, (rzc) this.c, (gqb) this.d, tL_error, (byte) 8));
                return;
            case 26:
                nm.h3(new k0b(tLObject, (yie) this.b, (zie) this.c, (TLRPC.TL_theme) this.d));
                return;
            case 27:
                nm.h3(new k0b((vse) this.b, tLObject, (String) this.c, (ze) this.d, (byte) 16));
                return;
            case 28:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error == null) {
                    Utilities.e.b(new k0b((Object) twoStepVerificationActivity, (Object) bArr, tLObject, (Object) bArr2, (byte) 20));
                    return;
                } else {
                    nm.h3(new joe(twoStepVerificationActivity, tL_error, (byte) 15));
                    return;
                }
            default:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((wic) this.c, (x7e) this.d, tLObject, tL_error);
                return;
        }
    }

    public zv8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
