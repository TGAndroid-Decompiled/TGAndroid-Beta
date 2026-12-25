package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tlgen.TLMethod_phone_getGroupCall;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class xn5 {
    public static void a(ef efVar, j31 j31Var, TLObject tLObject, final int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCall groupCall;
        LaunchActivity launchActivity;
        if (efVar != null) {
            efVar.dismiss();
        }
        if (j31Var != null) {
            j31Var.b();
        }
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            cq7.w1(i).p4(groupcall.users, false);
            cq7.w1(i).i4(groupcall.chats, false);
            if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (groupCall = conferenceCall.groupCall) != null && groupcall.call.id == groupCall.id && (launchActivity = LaunchActivity.N1) != null) {
                ul5.O0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
            ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
            ab3 ab3Var = new ab3();
            h01 h01Var = new h01(1, (z6c) ab3Var, (Context) activity, false);
            h01Var.E();
            LinearLayout m = pl4.m(activity, 1);
            m.setPadding(cn.M(14.0f), 0, cn.M(14.0f), cn.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(activity);
            int M = cn.M(80.0f);
            int i2 = d7c.xi;
            ShapeDrawable I = d7c.I(M, d7c.u0(i2, ab3Var));
            b8c M2 = f8c.M(i2);
            frameLayout.setBackground(I);
            f8c.j(frameLayout, I, M2, null, ab3Var);
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231097);
            frameLayout.addView(imageView, eff.e(56, 56, 17));
            m.addView(frameLayout, eff.t(80, 80, 1, 2, 21, 2, 13));
            int i3 = d7c.A6;
            tj6 a = eof.a(activity, 20.0f, i3, true, ab3Var);
            a.setText(uo6.M0(2131749104, null));
            a.setGravity(17);
            m.addView(a, eff.t(-1, -2, 1, 2, 0, 2, 4));
            List list = (List) Collection.EL.stream(arrayList).map(new m20((byte) 9)).filter(new Predicate() {
                public final Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final Predicate negate() {
                    return Predicate$CC.$default$negate(this);
                }

                public final Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override
                public final boolean test(Object obj) {
                    Long l = (Long) obj;
                    if (l.longValue() != yuc.h(i).e() && l.longValue() != 0) {
                        return true;
                    }
                    return false;
                }
            }).collect(Collectors.toList());
            boolean isEmpty = list.isEmpty();
            tj6 a2 = eof.a(activity, 14.0f, i3, false, ab3Var);
            a2.setText(cn.W2(uo6.M0(2131749110, null)));
            a2.setGravity(17);
            a2.setMaxWidth(ss5.a(a2.getText(), a2.getPaint()));
            m.addView(a2, eff.t(-1, -2, 1, 2, 0, 2, 23));
            if (!isEmpty) {
                View view = new View(activity);
                view.setBackgroundColor(-14012362);
                m.addView(view, eff.n(0.66f, -1, 7, 0, 0, 0, 0));
                df0 df0Var = new df0(activity, false);
                df0Var.setCentered(true);
                df0Var.setSize(cn.M(38.0f));
                int min = Math.min(3, list.size());
                df0Var.setCount(min);
                for (int i4 = 0; i4 < min; i4++) {
                    df0Var.b(i4, i, cq7.w1(i).b2((Long) list.get(i4)));
                }
                df0Var.a(false);
                m.addView(df0Var, eff.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
                tj6 a3 = eof.a(activity, 14.0f, d7c.A6, false, ab3Var);
                a3.setGravity(17);
                if (list.size() == 1) {
                    a3.setText(cn.W2(uo6.a0(null, null, 2131749106, im3.r(i, ((Long) list.get(0)).longValue()))));
                } else if (list.size() == 2) {
                    a3.setText(cn.W2(uo6.a0(null, null, 2131749105, im3.r(i, ((Long) list.get(0)).longValue()), im3.r(i, ((Long) list.get(1)).longValue()))));
                } else {
                    a3.setText(cn.W2(uo6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', im3.r(i, ((Long) list.get(0)).longValue()), im3.r(i, ((Long) list.get(1)).longValue()))));
                }
                a3.setMaxWidth(ss5.a(a3.getText(), a3.getPaint()));
                m.addView(a3, eff.t(-1, -2, 1, 2, 0, 2, 25));
            }
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
            linearLayout.setClipToPadding(false);
            linearLayout.setOrientation(0);
            int i5 = d7c.c6;
            k3a W = d7c.W(d7c.u0(i5, ab3Var), 20, 20);
            b8c M3 = f8c.M(i5);
            linearLayout.setBackground(W);
            f8c.j(linearLayout, W, null, M3, ab3Var);
            dl2 dl2Var = new dl2(24, ab3Var, activity);
            dl2Var.b(d7c.b7, d7c.d7, d7c.e7);
            dl2Var.setDrawUnchecked(true);
            dl2Var.a(cq7.g1().getBoolean("callmiconstart", true), false);
            dl2Var.setDrawBackgroundAsArc(10);
            linearLayout.addView(dl2Var, eff.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView = new TextView(activity);
            f8c.X(textView, d7c.d5, ab3Var);
            yw2.q(14.0f, 1, 2131749111, textView, null);
            linearLayout.addView(textView, eff.t(-2, -2, 16, 9, 0, 0, 0));
            m.addView(linearLayout, eff.t(-2, 38, 1, 0, 4, 0, 12));
            slf.b(linearLayout, 0.025f, 1.5f);
            linearLayout.setOnClickListener(new w75(dl2Var, (byte) 7));
            d81 d81Var = new d81(ab3Var, activity, true);
            d81Var.setRoundRadius(24);
            d81Var.i(uo6.M0(2131749112, null), false, true);
            m.addView(d81Var, eff.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
            h01Var.Q = m;
            d81Var.setOnClickListener(new tg2(h01Var, activity, dl2Var, i, tL_inputGroupCallSlug, (byte) 2));
            h01Var.E();
            h01Var.show();
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                e T = LaunchActivity.T();
                if (T != null) {
                    yw2.v(null, 2131748540, b61.b0(T), 2131624012, 36);
                    return;
                }
                return;
            }
            e T2 = LaunchActivity.T();
            if (T2 != null) {
                b61.b0(T2).g0(tL_error, false);
            }
        }
    }

    public static void b(Activity activity, int i, String str, j31 j31Var) {
        ef efVar;
        ConferenceCall conferenceCall;
        LaunchActivity launchActivity;
        TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
        tL_inputGroupCallSlug.slug = str;
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null) {
            TLRPC.InputGroupCall inputGroupCall = conferenceCall.inputGroupCall;
            if ((inputGroupCall instanceof TLRPC.TL_inputGroupCallSlug) && TextUtils.equals(inputGroupCall.slug, tL_inputGroupCallSlug.slug) && (launchActivity = LaunchActivity.N1) != null) {
                ul5.O0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
        }
        if (j31Var == null) {
            ef efVar2 = new ef(3, null, activity);
            efVar2.r(300L);
            efVar = efVar2;
        } else {
            efVar = null;
        }
        TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
        tLMethod_phone_getGroupCall.call = tL_inputGroupCallSlug;
        tLMethod_phone_getGroupCall.limit = 10;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod_phone_getGroupCall, new zw0(efVar, j31Var, i, activity, tL_inputGroupCallSlug, (byte) 4));
        if (j31Var != null) {
            j31Var.b = new wx2(i, sendRequest, (byte) 4);
            j31Var.d();
        }
    }
}
