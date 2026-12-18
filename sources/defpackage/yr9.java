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
public final class yr9 extends LinearLayout {
    public static final int c = 0;
    public TLRPC.RequestPeerType a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(zr9.a(cm.V2(on6.M0(i, null))));
            } else {
                arrayList.add(zr9.a(cm.V2(on6.M0(i2, null))));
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
                a(((TLRPC.TL_requestPeerTypeUser) requestPeerType).premium, 2131746945, 2131746946);
            } else {
                boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                if (z) {
                    a(requestPeerType.has_username, 2131746953, 2131746954);
                    Boolean bool = requestPeerType.bot_participant;
                    if (bool != null && bool.booleanValue()) {
                        arrayList.add(zr9.a(cm.V2(on6.M0(2131746956, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(zr9.a(cm.V2(on6.M0(2131746955, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131746947, 2131746948);
                    a(requestPeerType.forum, 2131746951, 2131746952);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(zr9.a(cm.V2(on6.M0(2131746950, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(zr9.a(cm.V2(on6.M0(2131746949, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.user_admin_rights;
                    SpannableStringBuilder V2 = cm.V2(on6.M0(2131746943, null));
                    SpannableStringBuilder V22 = cm.V2(on6.M0(2131746944, null));
                    if (tL_chatAdminRights != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (tL_chatAdminRights.change_info) {
                            if (z) {
                                M0 = on6.M0(2131751283, null);
                            } else {
                                M0 = on6.M0(2131751282, null);
                            }
                            le9.o(1, M0, arrayList2);
                        }
                        if (tL_chatAdminRights.post_messages && z) {
                            le9.o(1, on6.M0(2131751271, null), arrayList2);
                        }
                        if (tL_chatAdminRights.edit_messages && z) {
                            le9.o(1, on6.M0(2131751278, null), arrayList2);
                        }
                        if (tL_chatAdminRights.delete_messages) {
                            if (z) {
                                i = 2131751280;
                            } else {
                                i = 2131751275;
                            }
                            le9.o(1, on6.M0(i, null), arrayList2);
                        }
                        if (tL_chatAdminRights.ban_users && !z) {
                            le9.o(1, on6.M0(2131751287, null), arrayList2);
                        }
                        if (tL_chatAdminRights.invite_users) {
                            le9.o(1, on6.M0(2131751289, null), arrayList2);
                        }
                        if (tL_chatAdminRights.pin_messages && !z) {
                            le9.o(1, on6.M0(2131751272, null), arrayList2);
                        }
                        if (tL_chatAdminRights.add_admins) {
                            le9.o(1, on6.M0(2131751290, null), arrayList2);
                        }
                        if (tL_chatAdminRights.anonymous && !z) {
                            le9.o(1, on6.M0(2131751262, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_call) {
                            le9.o(1, on6.M0(2131744425, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_topics && !z) {
                            le9.o(1, on6.M0(2131748374, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(zr9.a(TextUtils.concat(V22, " ", ((zr9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(V2);
                            valueOf.append((CharSequence) " ");
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                if (i3 > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((zr9) arrayList2.get(i3)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(zr9.a(valueOf));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                qq5 qq5Var = new qq5(getContext(), 20);
                qq5Var.setText(on6.M0(2131746942, null));
                int i4 = j6c.X5;
                m7c.h(i4, null, qq5Var);
                addView(qq5Var, zdf.o(-1, -2));
                View qr4Var = new qr4(getContext(), 9, (byte) 1);
                qr4Var.setBackground(null);
                m7c.h(i4, null, qr4Var);
                addView(qr4Var, zdf.o(-1, -2));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    zr9 zr9Var = (zr9) obj;
                    Context context = getContext();
                    t1 t1Var = new t1((byte) 8, context, false);
                    m7c.h(j6c.X5, null, t1Var);
                    t1Var.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    if (zr9Var.a <= 0) {
                        i2 = 2131231631;
                    } else {
                        i2 = 2131231632;
                    }
                    imageView.setImageResource(i2);
                    m7c.s(imageView, j6c.F6, null, PorterDuff.Mode.MULTIPLY);
                    t1Var.addView(imageView, zdf.q(20, 20, 0.0f, 51, ((zr9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    m7c.X(textView, j6c.t6, null);
                    textView.setSingleLine(false);
                    textView.setText(zr9Var.b);
                    t1Var.addView(textView, zdf.t(-1, -2, 1, 6, 4, 24, 4));
                    addView(t1Var, zdf.o(-1, -2));
                }
                int i6 = j6c.X5;
                View qr4Var2 = new qr4(getContext(), 12, (byte) 1);
                qr4Var2.setBackground(null);
                m7c.h(i6, null, qr4Var2);
                addView(qr4Var2, zdf.o(-1, -2));
                Drawable W0 = j6c.W0(getContext(), 2131231238, j6c.V6);
                View qr4Var3 = new qr4(getContext(), 12, (byte) 1);
                qr4Var3.setBackground(W0);
                addView(qr4Var3, zdf.o(-1, -2));
            }
        }
    }
}
