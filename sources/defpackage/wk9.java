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
public final class wk9 extends LinearLayout {
    public static final int c = 0;
    public TLRPC.RequestPeerType a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(xk9.a(bm.V2(fi6.M0(i, null))));
            } else {
                arrayList.add(xk9.a(bm.V2(fi6.M0(i2, null))));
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
                a(((TLRPC.TL_requestPeerTypeUser) requestPeerType).premium, 2131746981, 2131746982);
            } else {
                boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                if (z) {
                    a(requestPeerType.has_username, 2131746989, 2131746990);
                    Boolean bool = requestPeerType.bot_participant;
                    if (bool != null && bool.booleanValue()) {
                        arrayList.add(xk9.a(bm.V2(fi6.M0(2131746992, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(xk9.a(bm.V2(fi6.M0(2131746991, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131746983, 2131746984);
                    a(requestPeerType.forum, 2131746987, 2131746988);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(xk9.a(bm.V2(fi6.M0(2131746986, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(xk9.a(bm.V2(fi6.M0(2131746985, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.user_admin_rights;
                    SpannableStringBuilder V2 = bm.V2(fi6.M0(2131746979, null));
                    SpannableStringBuilder V22 = bm.V2(fi6.M0(2131746980, null));
                    if (tL_chatAdminRights != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (tL_chatAdminRights.change_info) {
                            if (z) {
                                M0 = fi6.M0(2131751283, null);
                            } else {
                                M0 = fi6.M0(2131751282, null);
                            }
                            a37.q(1, M0, arrayList2);
                        }
                        if (tL_chatAdminRights.post_messages && z) {
                            a37.q(1, fi6.M0(2131751271, null), arrayList2);
                        }
                        if (tL_chatAdminRights.edit_messages && z) {
                            a37.q(1, fi6.M0(2131751278, null), arrayList2);
                        }
                        if (tL_chatAdminRights.delete_messages) {
                            if (z) {
                                i = 2131751280;
                            } else {
                                i = 2131751275;
                            }
                            a37.q(1, fi6.M0(i, null), arrayList2);
                        }
                        if (tL_chatAdminRights.ban_users && !z) {
                            a37.q(1, fi6.M0(2131751287, null), arrayList2);
                        }
                        if (tL_chatAdminRights.invite_users) {
                            a37.q(1, fi6.M0(2131751289, null), arrayList2);
                        }
                        if (tL_chatAdminRights.pin_messages && !z) {
                            a37.q(1, fi6.M0(2131751272, null), arrayList2);
                        }
                        if (tL_chatAdminRights.add_admins) {
                            a37.q(1, fi6.M0(2131751290, null), arrayList2);
                        }
                        if (tL_chatAdminRights.anonymous && !z) {
                            a37.q(1, fi6.M0(2131751262, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_call) {
                            a37.q(1, fi6.M0(2131744461, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_topics && !z) {
                            a37.q(1, fi6.M0(2131748410, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(xk9.a(TextUtils.concat(V22, " ", ((xk9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(V2);
                            valueOf.append((CharSequence) " ");
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                if (i3 > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((xk9) arrayList2.get(i3)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(xk9.a(valueOf));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                tl5 tl5Var = new tl5(getContext(), 20);
                tl5Var.setText(fi6.M0(2131746978, null));
                int i4 = vxb.X5;
                xyb.h(i4, null, tl5Var);
                addView(tl5Var, x2f.o(-1, -2));
                View vn4Var = new vn4(getContext(), 9, (byte) 1);
                vn4Var.setBackground(null);
                xyb.h(i4, null, vn4Var);
                addView(vn4Var, x2f.o(-1, -2));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    xk9 xk9Var = (xk9) obj;
                    Context context = getContext();
                    u1 u1Var = new u1((byte) 8, context, false);
                    xyb.h(vxb.X5, null, u1Var);
                    u1Var.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    if (xk9Var.a <= 0) {
                        i2 = 2131231629;
                    } else {
                        i2 = 2131231630;
                    }
                    imageView.setImageResource(i2);
                    xyb.s(imageView, vxb.F6, null, PorterDuff.Mode.MULTIPLY);
                    u1Var.addView(imageView, x2f.q(20, 20, 0.0f, 51, ((xk9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    xyb.X(textView, vxb.t6, null);
                    textView.setSingleLine(false);
                    textView.setText(xk9Var.b);
                    u1Var.addView(textView, x2f.t(-1, -2, 1, 6, 4, 24, 4));
                    addView(u1Var, x2f.o(-1, -2));
                }
                int i6 = vxb.X5;
                View vn4Var2 = new vn4(getContext(), 12, (byte) 1);
                vn4Var2.setBackground(null);
                xyb.h(i6, null, vn4Var2);
                addView(vn4Var2, x2f.o(-1, -2));
                Drawable W0 = vxb.W0(getContext(), 2131231236, vxb.V6);
                View vn4Var3 = new vn4(getContext(), 12, (byte) 1);
                vn4Var3.setBackground(W0);
                addView(vn4Var3, x2f.o(-1, -2));
            }
        }
    }
}
