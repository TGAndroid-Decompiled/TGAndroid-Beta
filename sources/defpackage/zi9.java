package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class zi9 extends LinearLayout {
    public static final int c = 0;
    public TLRPC.RequestPeerType a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(aj9.a(ul.U2(fg6.M0(i, null))));
            } else {
                arrayList.add(aj9.a(ul.U2(fg6.M0(i2, null))));
            }
        }
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        int i;
        String M0;
        int i2;
        ArrayList arrayList = this.b;
        if (this.a != requestPeerType) {
            this.a = requestPeerType;
            removeAllViews();
            arrayList.clear();
            if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                a(((TLRPC.TL_requestPeerTypeUser) requestPeerType).premium, 2131747014, 2131747015);
            } else {
                boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                if (z) {
                    a(requestPeerType.has_username, 2131747022, 2131747023);
                    Boolean bool = requestPeerType.bot_participant;
                    if (bool != null && bool.booleanValue()) {
                        arrayList.add(aj9.a(ul.U2(fg6.M0(2131747025, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(aj9.a(ul.U2(fg6.M0(2131747024, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131747016, 2131747017);
                    a(requestPeerType.forum, 2131747020, 2131747021);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(aj9.a(ul.U2(fg6.M0(2131747019, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(aj9.a(ul.U2(fg6.M0(2131747018, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.user_admin_rights;
                    SpannableStringBuilder U2 = ul.U2(fg6.M0(2131747012, null));
                    SpannableStringBuilder U22 = ul.U2(fg6.M0(2131747013, null));
                    if (tL_chatAdminRights != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (tL_chatAdminRights.change_info) {
                            if (z) {
                                M0 = fg6.M0(2131751282, null);
                            } else {
                                M0 = fg6.M0(2131751281, null);
                            }
                            ez6.q(1, M0, arrayList2);
                        }
                        if (tL_chatAdminRights.post_messages && z) {
                            ez6.q(1, fg6.M0(2131751270, null), arrayList2);
                        }
                        if (tL_chatAdminRights.edit_messages && z) {
                            ez6.q(1, fg6.M0(2131751277, null), arrayList2);
                        }
                        if (tL_chatAdminRights.delete_messages) {
                            if (z) {
                                i = 2131751279;
                            } else {
                                i = 2131751274;
                            }
                            ez6.q(1, fg6.M0(i, null), arrayList2);
                        }
                        if (tL_chatAdminRights.ban_users && !z) {
                            ez6.q(1, fg6.M0(2131751286, null), arrayList2);
                        }
                        if (tL_chatAdminRights.invite_users) {
                            ez6.q(1, fg6.M0(2131751288, null), arrayList2);
                        }
                        if (tL_chatAdminRights.pin_messages && !z) {
                            ez6.q(1, fg6.M0(2131751271, null), arrayList2);
                        }
                        if (tL_chatAdminRights.add_admins) {
                            ez6.q(1, fg6.M0(2131751289, null), arrayList2);
                        }
                        if (tL_chatAdminRights.anonymous && !z) {
                            ez6.q(1, fg6.M0(2131751261, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_call) {
                            ez6.q(1, fg6.M0(2131744500, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_topics && !z) {
                            ez6.q(1, fg6.M0(2131748436, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(aj9.a(TextUtils.concat(U22, " ", ((aj9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(U2);
                            valueOf.append((CharSequence) " ");
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                if (i3 > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((aj9) arrayList2.get(i3)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(aj9.a(valueOf));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                vj5 vj5Var = new vj5(getContext(), 20);
                vj5Var.setText(fg6.M0(2131747011, null));
                int i4 = svb.d6;
                qwb.h(i4, null, vj5Var);
                addView(vj5Var, n0f.o(-1, -2));
                View en4Var = new en4(getContext(), 9, (byte) 1);
                en4Var.setBackground(null);
                qwb.h(i4, null, en4Var);
                addView(en4Var, n0f.o(-1, -2));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    aj9 aj9Var = (aj9) obj;
                    Context context = getContext();
                    u1 u1Var = new u1((byte) 8, context, false);
                    qwb.h(svb.d6, null, u1Var);
                    u1Var.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    if (aj9Var.a <= 0) {
                        i2 = 2131231629;
                    } else {
                        i2 = 2131231630;
                    }
                    imageView.setImageResource(i2);
                    qwb.s(imageView, svb.L6, null, PorterDuff.Mode.MULTIPLY);
                    u1Var.addView(imageView, n0f.q(20, 20, 0.0f, 51, ((aj9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    qwb.X(textView, svb.z6, null);
                    textView.setSingleLine(false);
                    textView.setText(aj9Var.b);
                    u1Var.addView(textView, n0f.t(-1, -2, 1, 6, 4, 24, 4));
                    addView(u1Var, n0f.o(-1, -2));
                }
                int i6 = svb.d6;
                View en4Var2 = new en4(getContext(), 12, (byte) 1);
                en4Var2.setBackground(null);
                qwb.h(i6, null, en4Var2);
                addView(en4Var2, n0f.o(-1, -2));
                Drawable X0 = svb.X0(getContext(), 2131231236, svb.b7);
                View en4Var3 = new en4(getContext(), 12, (byte) 1);
                en4Var3.setBackground(X0);
                addView(en4Var3, n0f.o(-1, -2));
            }
        }
    }
}
