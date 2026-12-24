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
public final class wm9 extends LinearLayout {
    public static final int c = 0;
    public TLRPC.RequestPeerType a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(xm9.a(bm.W2(wi6.M0(i, null))));
            } else {
                arrayList.add(xm9.a(bm.W2(wi6.M0(i2, null))));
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
                a(((TLRPC.TL_requestPeerTypeUser) requestPeerType).premium, 2131746932, 2131746933);
            } else {
                boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                if (z) {
                    a(requestPeerType.has_username, 2131746940, 2131746941);
                    Boolean bool = requestPeerType.bot_participant;
                    if (bool != null && bool.booleanValue()) {
                        arrayList.add(xm9.a(bm.W2(wi6.M0(2131746943, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(xm9.a(bm.W2(wi6.M0(2131746942, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131746934, 2131746935);
                    a(requestPeerType.forum, 2131746938, 2131746939);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(xm9.a(bm.W2(wi6.M0(2131746937, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(xm9.a(bm.W2(wi6.M0(2131746936, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.user_admin_rights;
                    SpannableStringBuilder W2 = bm.W2(wi6.M0(2131746930, null));
                    SpannableStringBuilder W22 = bm.W2(wi6.M0(2131746931, null));
                    if (tL_chatAdminRights != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (tL_chatAdminRights.change_info) {
                            if (z) {
                                M0 = wi6.M0(2131751280, null);
                            } else {
                                M0 = wi6.M0(2131751279, null);
                            }
                            j47.q(1, M0, arrayList2);
                        }
                        if (tL_chatAdminRights.post_messages && z) {
                            j47.q(1, wi6.M0(2131751268, null), arrayList2);
                        }
                        if (tL_chatAdminRights.edit_messages && z) {
                            j47.q(1, wi6.M0(2131751275, null), arrayList2);
                        }
                        if (tL_chatAdminRights.delete_messages) {
                            if (z) {
                                i = 2131751277;
                            } else {
                                i = 2131751272;
                            }
                            j47.q(1, wi6.M0(i, null), arrayList2);
                        }
                        if (tL_chatAdminRights.ban_users && !z) {
                            j47.q(1, wi6.M0(2131751284, null), arrayList2);
                        }
                        if (tL_chatAdminRights.invite_users) {
                            j47.q(1, wi6.M0(2131751286, null), arrayList2);
                        }
                        if (tL_chatAdminRights.pin_messages && !z) {
                            j47.q(1, wi6.M0(2131751269, null), arrayList2);
                        }
                        if (tL_chatAdminRights.add_admins) {
                            j47.q(1, wi6.M0(2131751287, null), arrayList2);
                        }
                        if (tL_chatAdminRights.anonymous && !z) {
                            j47.q(1, wi6.M0(2131751259, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_call) {
                            j47.q(1, wi6.M0(2131744382, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_topics && !z) {
                            j47.q(1, wi6.M0(2131748361, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(xm9.a(TextUtils.concat(W22, " ", ((xm9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(W2);
                            valueOf.append((CharSequence) " ");
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                if (i3 > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((xm9) arrayList2.get(i3)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(xm9.a(valueOf));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                jm5 jm5Var = new jm5(getContext(), 20);
                jm5Var.setText(wi6.M0(2131746929, null));
                int i4 = p0c.X5;
                r1c.h(i4, null, jm5Var);
                addView(jm5Var, o6f.o(-1, -2));
                View vn4Var = new vn4(getContext(), 9, (byte) 1);
                vn4Var.setBackground(null);
                r1c.h(i4, null, vn4Var);
                addView(vn4Var, o6f.o(-1, -2));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    xm9 xm9Var = (xm9) obj;
                    Context context = getContext();
                    u1 u1Var = new u1((byte) 8, context, false);
                    r1c.h(p0c.X5, null, u1Var);
                    u1Var.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    if (xm9Var.a <= 0) {
                        i2 = 2131231631;
                    } else {
                        i2 = 2131231632;
                    }
                    imageView.setImageResource(i2);
                    r1c.s(imageView, p0c.F6, null, PorterDuff.Mode.MULTIPLY);
                    u1Var.addView(imageView, o6f.q(20, 20, 0.0f, 51, ((xm9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    r1c.X(textView, p0c.t6, null);
                    textView.setSingleLine(false);
                    textView.setText(xm9Var.b);
                    u1Var.addView(textView, o6f.t(-1, -2, 1, 6, 4, 24, 4));
                    addView(u1Var, o6f.o(-1, -2));
                }
                int i6 = p0c.X5;
                View vn4Var2 = new vn4(getContext(), 12, (byte) 1);
                vn4Var2.setBackground(null);
                r1c.h(i6, null, vn4Var2);
                addView(vn4Var2, o6f.o(-1, -2));
                Drawable X0 = p0c.X0(getContext(), 2131231238, p0c.V6);
                View vn4Var3 = new vn4(getContext(), 12, (byte) 1);
                vn4Var3.setBackground(X0);
                addView(vn4Var3, o6f.o(-1, -2));
            }
        }
    }
}
