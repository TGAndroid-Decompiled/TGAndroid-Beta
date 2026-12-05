package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xs0 implements View.OnClickListener {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final KeyEvent.Callback d;
    public final Object e;
    public final Object f;
    public final Object h;

    public xs0(kt0 kt0Var, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, p pVar, int i, long j, av0 av0Var) {
        this.d = kt0Var;
        this.e = tL_messages_preparedInlineMessage;
        this.f = pVar;
        this.c = i;
        this.b = j;
        this.h = av0Var;
    }

    @Override
    public final void onClick(View view) {
        av0 av0Var;
        byte b = this.a;
        int i = 0;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                final kt0 kt0Var = (kt0) callback;
                final TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage = (TLRPC.TL_messages_preparedInlineMessage) obj3;
                final p pVar = (p) obj2;
                av0 av0Var2 = (av0) obj;
                final e S = LaunchActivity.S();
                if (S != null) {
                    kt0Var.S1 = true;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 1);
                    if (!tL_messages_preparedInlineMessage.peer_types.isEmpty()) {
                        bundle.putBoolean("allowGroups", false);
                        bundle.putBoolean("allowMegagroups", false);
                        bundle.putBoolean("allowLegacyGroups", false);
                        bundle.putBoolean("allowUsers", false);
                        bundle.putBoolean("allowChannels", false);
                        bundle.putBoolean("allowBots", false);
                        ArrayList<TLRPC.InlineQueryPeerType> arrayList = tL_messages_preparedInlineMessage.peer_types;
                        int size = arrayList.size();
                        while (i < size) {
                            TLRPC.InlineQueryPeerType inlineQueryPeerType = arrayList.get(i);
                            int i2 = i + 1;
                            TLRPC.InlineQueryPeerType inlineQueryPeerType2 = inlineQueryPeerType;
                            if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypePM) {
                                bundle.putBoolean("allowUsers", true);
                                av0Var = av0Var2;
                            } else {
                                av0Var = av0Var2;
                                if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeBotPM) {
                                    bundle.putBoolean("allowBots", true);
                                } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeBroadcast) {
                                    bundle.putBoolean("allowChannels", true);
                                } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeChat) {
                                    bundle.putBoolean("allowLegacyGroups", true);
                                } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeMegagroup) {
                                    bundle.putBoolean("allowMegagroups", true);
                                }
                            }
                            av0Var2 = av0Var;
                            i = i2;
                        }
                    }
                    it0 it0Var = new it0(kt0Var, bundle, pVar);
                    final int i3 = this.c;
                    final long j = this.b;
                    it0Var.E2 = new ll3() {
                        @Override
                        public final boolean F() {
                            return false;
                        }

                        @Override
                        public final boolean r(rl3 rl3Var, ArrayList arrayList2, CharSequence charSequence, boolean z, boolean z2, int i4, int i5, f7c f7cVar) {
                            String str;
                            TLRPC.TL_forumTopic f;
                            TLRPC.Message message;
                            ArrayList arrayList3 = new ArrayList();
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (true) {
                                str = null;
                                r5 = null;
                                r5 = null;
                                e97 e97Var = null;
                                if (i6 >= size2) {
                                    break;
                                }
                                Object obj4 = arrayList2.get(i6);
                                i6++;
                                zj7 zj7Var = (zj7) obj4;
                                long j2 = zj7Var.a;
                                long j3 = zj7Var.b;
                                if (!uh3.B(j2)) {
                                    int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                                    int i8 = i3;
                                    if (i7 != 0 && (f = kh7.s1(i8).j4.f(-j2, j3)) != null && (message = f.topicStartMessage) != null) {
                                        e97Var = new e97(i8, message, false, false);
                                        e97Var.p = true;
                                    }
                                    e97 e97Var2 = e97Var;
                                    HashMap hashMap = new HashMap();
                                    TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage2 = tL_messages_preparedInlineMessage;
                                    hashMap.put("query_id", String.valueOf(tL_messages_preparedInlineMessage2.query_id));
                                    hashMap.put("id", String.valueOf(tL_messages_preparedInlineMessage2.result.id));
                                    hashMap.put("bot", String.valueOf(j));
                                    kea.R(i4, j2, 0L, 0L, k5.a(i8), null, e97Var2, e97Var2, null, hashMap, tL_messages_preparedInlineMessage2.result, null, S, z2);
                                    if (charSequence != null) {
                                        kea.B(i8).q0(iea.b(charSequence.toString(), j2, e97Var2, e97Var2, null, true, null, null, null, true, 0, 0, null, false));
                                    }
                                    arrayList3.add(Long.valueOf(j2));
                                }
                            }
                            kt0 kt0Var2 = kt0.this;
                            if (!kt0Var2.T1) {
                                kt0Var2.T1 = true;
                                if (arrayList3.size() <= 0) {
                                    str = "USER_DECLINED";
                                }
                                pVar.a(str, arrayList3);
                            }
                            if (f7cVar != null) {
                                f7cVar.finishFragment();
                                rl3Var.removeSelfFromStack();
                                return true;
                            }
                            rl3Var.finishFragment();
                            return true;
                        }

                        @Override
                        public final boolean t(rl3 rl3Var) {
                            return false;
                        }
                    };
                    S.presentFragment(it0Var);
                    kt0Var.dismiss();
                    av0Var2.run();
                    return;
                }
                return;
            default:
                ml6 ml6Var = (ml6) callback;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                b61 b61Var = ml6Var.b;
                if (!b61Var.R) {
                    b61Var.setLoading(true);
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = str;
                    tL_inputStorePaymentAuthCode.amount = this.b;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "";
                    }
                    tL_inputStorePaymentAuthCode.phone_code_hash = str2;
                    tL_inputStorePaymentAuthCode.phone_number = str3;
                    tL_inputStorePaymentAuthCode.premium_days = this.c;
                    TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = new TLRPC.TL_inputInvoicePremiumAuthCode();
                    tL_inputInvoicePremiumAuthCode.purpose = tL_inputStorePaymentAuthCode;
                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                    tL_payments_getPaymentForm.invoice = tL_inputInvoicePremiumAuthCode;
                    JSONObject u = vx0.u(null, false);
                    if (u != null) {
                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                        tL_dataJSON.data = u.toString();
                        tL_payments_getPaymentForm.flags |= 1;
                    }
                    ml6Var.w.getConnectionsManager().sendRequest(tL_payments_getPaymentForm, new oa5(ml6Var, tL_inputInvoicePremiumAuthCode, tL_inputStorePaymentAuthCode, (byte) 10), 74);
                    return;
                }
                return;
        }
    }

    public xs0(ml6 ml6Var, String str, long j, String str2, String str3, int i) {
        this.d = ml6Var;
        this.e = str;
        this.b = j;
        this.f = str2;
        this.h = str3;
        this.c = i;
    }
}
