package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.webrtc.VideoSource;
public final class w4a implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public w4a(WalletEngine2 walletEngine2, byte[] bArr, g95 g95Var, String str, g95 g95Var2, fkc fkcVar) {
        this.a = (byte) 15;
        this.c = walletEngine2;
        this.h = bArr;
        this.d = g95Var;
        this.e = str;
        this.f = g95Var2;
        this.b = fkcVar;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        int M;
        int i4;
        int i5;
        int M2;
        int i6;
        int i7;
        int i8;
        int i9;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        String str;
        e S;
        String str2;
        long j = 0;
        TLRPC.PhotoSize photoSize = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                z4a z4aVar = (z4a) this.c;
                wd wdVar = (wd) this.e;
                TLObject tLObject = (TLObject) this.f;
                byte[] bArr = (byte[]) this.h;
                TLRPC.User user = (TLRPC.User) this.b;
                z4aVar.n = false;
                if (!((Activity) this.d).isFinishing()) {
                    try {
                        wdVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        if4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                z4aVar.getMessagesController().g4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = ai3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = z4aVar.getConnectionsManager().getCurrentTime();
                z4aVar.getMessagesController().T.k(tL_dialog.id, tL_dialog);
                z4aVar.getMessagesController().y.add(tL_dialog);
                z4aVar.getMessagesController().i5(null);
                gk7 messagesStorage = z4aVar.getMessagesStorage();
                messagesStorage.a.b(new c37(messagesStorage, encryptedChat, user, tL_dialog, (byte) 10));
                z4aVar.getNotificationCenter().k(3, new Object[0]);
                z4aVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new lx9(z4aVar, (byte) 9));
                return;
            case 1:
                final f9a f9aVar = (f9a) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.e;
                TLRPC.User user2 = (TLRPC.User) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) this.h;
                if (tL_error != null) {
                    if (f9aVar.a2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(f9aVar.a2);
                                if (se2.V(f9aVar.O1)) {
                                    i9 = 2131751280;
                                } else {
                                    i9 = 2131751273;
                                }
                                alertDialog$Builder.a.S = fg6.M0(i9, null);
                                alertDialog$Builder.a.U = ul.U2(fg6.a0(null, null, 2131751250, f9aVar.O1.title, ijc.k(user2, true)));
                                alertDialog$Builder.j(fg6.M0(2131751254, null), new b7a(f9aVar, user2, (byte) 2));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), new td() {
                                    @Override
                                    public final void r(wd wdVar2, int i10) {
                                        byte b = r2;
                                        f9a f9aVar2 = f9aVar;
                                        switch (b) {
                                            case 0:
                                                f9aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    f9aVar2.dismiss();
                                                    S2.presentFragment(new lfc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                f9aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                f9aVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                                alertDialog$Builder.o();
                                return;
                            }
                            return;
                        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                ConnectionsManager.getInstance(f9aVar.a).sendRequest(new TL_account.getPassword(), new ju8(f9aVar, twoStepVerificationActivity, user2, (byte) 7), 8);
                                return;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (f9aVar.a2 != null && !uic.h(k5.a(f9aVar.a).a).p()) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        new z86(5, f9aVar.a, null, f9aVar.a2, S2);
                                        return;
                                    }
                                    return;
                                }
                                e S3 = LaunchActivity.S();
                                if (S3 != null) {
                                    f9aVar.dismiss();
                                    S3.presentFragment(new v4c(1));
                                    return;
                                }
                                return;
                            } else {
                                if (twoStepVerificationActivity != null) {
                                    twoStepVerificationActivity.t0();
                                    twoStepVerificationActivity.finishFragment();
                                }
                                e S4 = LaunchActivity.S();
                                if (S4 != null) {
                                    xj.e0(tL_error, S4, se2.V(f9aVar.O1), se2.Y(f9aVar.O1), tL_channels_editCreator);
                                    return;
                                }
                                return;
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.t0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(f9aVar.a2);
                            alertDialog$Builder2.a.S = fg6.M0(2131751255, null);
                            LinearLayout linearLayout = new LinearLayout(f9aVar.a2);
                            linearLayout.setPadding(ul.M(24.0f), ul.M(2.0f), ul.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(f9aVar.a2);
                            int i10 = svb.j5;
                            qwb.X(textView, i10, null);
                            textView.setTextSize(1, 16.0f);
                            if (fg6.a0) {
                                i2 = 5;
                            } else {
                                i2 = 3;
                            }
                            textView.setGravity(i2 | 48);
                            if (se2.V(f9aVar.O1)) {
                                to9.r(null, null, 2131751241, new Object[]{ijc.k(user2, true)}, textView);
                            } else {
                                to9.r(null, null, 2131751259, new Object[]{ijc.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, n0f.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(f9aVar.a2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, n0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(f9aVar.a2);
                            imageView.setImageResource(2131231630);
                            if (fg6.a0) {
                                i3 = ul.M(11.0f);
                            } else {
                                i3 = 0;
                            }
                            int M3 = ul.M(9.0f);
                            if (fg6.a0) {
                                M = 0;
                            } else {
                                M = ul.M(11.0f);
                            }
                            imageView.setPadding(i3, M3, M, 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            qwb.s(imageView, i10, null, mode);
                            TextView textView2 = new TextView(f9aVar.a2);
                            qwb.X(textView2, i10, null);
                            textView2.setTextSize(1, 16.0f);
                            if (fg6.a0) {
                                i4 = 5;
                            } else {
                                i4 = 3;
                            }
                            textView2.setGravity(i4 | 48);
                            textView2.setText(ul.U2(fg6.M0(2131751258, null)));
                            if (fg6.a0) {
                                linearLayout2.addView(textView2, n0f.o(-1, -2));
                                linearLayout2.addView(imageView, n0f.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, n0f.o(-2, -2));
                                linearLayout2.addView(textView2, n0f.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(f9aVar.a2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, n0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(f9aVar.a2);
                            imageView2.setImageResource(2131231630);
                            if (fg6.a0) {
                                i5 = ul.M(11.0f);
                            } else {
                                i5 = 0;
                            }
                            int M4 = ul.M(9.0f);
                            if (fg6.a0) {
                                M2 = 0;
                            } else {
                                M2 = ul.M(11.0f);
                            }
                            imageView2.setPadding(i5, M4, M2, 0);
                            qwb.s(imageView2, i10, null, mode);
                            TextView textView3 = new TextView(f9aVar.a2);
                            qwb.X(textView3, i10, null);
                            textView3.setTextSize(1, 16.0f);
                            if (fg6.a0) {
                                i6 = 5;
                            } else {
                                i6 = 3;
                            }
                            textView3.setGravity(i6 | 48);
                            textView3.setText(ul.U2(fg6.M0(2131751257, null)));
                            if (fg6.a0) {
                                linearLayout3.addView(textView3, n0f.o(-1, -2));
                                i7 = 5;
                                linearLayout3.addView(imageView2, n0f.r(-2, -2, 5));
                            } else {
                                i7 = 5;
                                linearLayout3.addView(imageView2, n0f.o(-2, -2));
                                linearLayout3.addView(textView3, n0f.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                alertDialog$Builder2.j(fg6.M0(2131751249, null), new td() {
                                    @Override
                                    public final void r(wd wdVar2, int i102) {
                                        byte b = r2;
                                        f9a f9aVar2 = f9aVar;
                                        switch (b) {
                                            case 0:
                                                f9aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    f9aVar2.dismiss();
                                                    S22.presentFragment(new lfc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                f9aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                f9aVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                                alertDialog$Builder2.g(fg6.M0(2131752563, null), new td() {
                                    @Override
                                    public final void r(wd wdVar2, int i102) {
                                        byte b = r2;
                                        f9a f9aVar2 = f9aVar;
                                        switch (b) {
                                            case 0:
                                                f9aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    f9aVar2.dismiss();
                                                    S22.presentFragment(new lfc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                f9aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                f9aVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(f9aVar.a2);
                                qwb.X(textView4, i10, null);
                                textView4.setTextSize(1, 16.0f);
                                if (fg6.a0) {
                                    i8 = i7;
                                } else {
                                    i8 = 3;
                                }
                                to9.q(textView4, i8 | 48, null, 2131751256);
                                linearLayout.addView(textView4, n0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(fg6.M0(2131747506, null), new td() {
                                    @Override
                                    public final void r(wd wdVar2, int i102) {
                                        byte b = r2;
                                        f9a f9aVar2 = f9aVar;
                                        switch (b) {
                                            case 0:
                                                f9aVar2.Y1.setLoading(false);
                                                return;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    f9aVar2.dismiss();
                                                    S22.presentFragment(new lfc(6, null));
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                f9aVar2.Y1.setLoading(false);
                                                return;
                                            default:
                                                f9aVar2.Y1.setLoading(false);
                                                return;
                                        }
                                    }
                                });
                            }
                            alertDialog$Builder2.o();
                            return;
                        }
                    }
                    return;
                } else if (tL_inputCheckPasswordSRP != null) {
                    ne neVar = f9aVar.Q1;
                    if (neVar != null) {
                        neVar.run();
                    }
                    f9aVar.dismiss();
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                    return;
                } else {
                    return;
                }
            case 2:
                vea veaVar = (vea) this.c;
                String str3 = (String) this.e;
                ArrayList arrayList = (ArrayList) this.h;
                ubb ubbVar = (ubb) this.b;
                qea qeaVar = new qea(veaVar);
                qeaVar.f = (String) this.d;
                qeaVar.e = str3;
                qeaVar.g = (String) this.f;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    oea oeaVar = (oea) arrayList.get(i11);
                    File file = new File(oeaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != 0) {
                            qeaVar.h += length;
                            qeaVar.d.add(oeaVar);
                            qeaVar.a.put(oeaVar.a, oeaVar);
                            hashMap.put(oeaVar.a, qeaVar);
                        }
                    }
                    if (i11 == 0) {
                        ul.e3(new lx9(ubbVar, (byte) 23));
                        return;
                    }
                }
                ul.e3(new rv7(veaVar, qeaVar, hashMap, str3, ubbVar, (byte) 22));
                return;
            case 3:
                vea veaVar2 = (vea) this.c;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.d;
                k97 k97Var = (k97) this.e;
                File file2 = (File) this.f;
                hea heaVar = (hea) this.h;
                String str4 = (String) this.b;
                if (tL_photo != null) {
                    TLRPC.Message message = k97Var.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(k97Var.k);
                    veaVar2.getMessagesStorage().l1(arrayList2, false, true, false, 0, false, k97Var.r1 ? 1 : 0, 0L);
                    veaVar2.getNotificationCenter().k(51, k97Var.k);
                    heaVar.g = (TLRPC.PhotoSize) f10.g(1, tL_photo.sizes);
                    heaVar.h = tL_photo;
                    heaVar.l = null;
                    if (heaVar.e == 4) {
                        heaVar.p = true;
                        veaVar2.L(heaVar, heaVar.x.indexOf(k97Var));
                        return;
                    }
                    veaVar2.L(heaVar, -1);
                    return;
                }
                if (j21.a) {
                    StringBuilder p = er8.p("can't load image ", str4, " to file ");
                    p.append(file2.toString());
                    if4.d(p.toString());
                }
                heaVar.c();
                return;
            case 4:
                vea veaVar3 = (vea) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                hea heaVar2 = (hea) this.e;
                String str5 = (String) this.h;
                k97 k97Var2 = (k97) this.b;
                if (tLObject2 instanceof TLRPC.TL_messageMediaPhoto) {
                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo;
                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                    tL_inputPhoto.id = photo.id;
                    tL_inputPhoto.access_hash = photo.access_hash;
                    tL_inputPhoto.file_reference = photo.file_reference;
                    if (inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) {
                        inputMedia.flags |= 64;
                        inputMedia.video_cover = tL_inputPhoto;
                    } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                        inputMedia.flags |= 8;
                        inputMedia.video_cover = tL_inputPhoto;
                    }
                    heaVar2.j = null;
                    heaVar2.i = null;
                    HashMap hashMap2 = heaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str5 + "_ct");
                    }
                    int indexOf = heaVar2.x.indexOf(k97Var2);
                    ArrayList arrayList3 = heaVar2.A;
                    if (arrayList3 != null && indexOf >= 0 && indexOf < arrayList3.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) heaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = heaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str5 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) heaVar2.E.get(str5 + "_t");
                        }
                    }
                    heaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        heaVar2.p = true;
                        veaVar3.L(heaVar2, indexOf);
                        return;
                    }
                    veaVar3.s0(heaVar2, false);
                    return;
                }
                heaVar2.c();
                return;
            case 5:
                final m2b m2bVar = (m2b) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.h;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                m2bVar.getClass();
                if (tLObject3 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject3;
                    ArrayList<TLRPC.TL_labeledPrice> arrayList4 = paymentForm.invoice.prices;
                    int size2 = arrayList4.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        TLRPC.TL_labeledPrice tL_labeledPrice = arrayList4.get(i12);
                        i12++;
                        j += tL_labeledPrice.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(m2bVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(ul.M(23.0f), 0, ul.M(23.0f), 0);
                    TextView b = s8f.b(m2bVar.getContext(), 16.0f, svb.j5, false, null);
                    b.setText(fg6.M0(2131749992, null));
                    linearLayout4.addView(b, n0f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    zqb zqbVar = new zqb(m2bVar.getContext(), m2bVar.H0);
                    xqb b2 = zqbVar.b(charSequence);
                    b2.setFilled(true);
                    hxa hxaVar = (hxa) b2.getChildAt(0);
                    hxaVar.setTextSize(1, 12.0f);
                    hxaVar.setGravity(17);
                    linearLayout4.addView(zqbVar, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, m2bVar.H0, m2bVar.getContext());
                    alertDialog$Builder3.a.S = fg6.M0(2131749991, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(fg6.M0(2131752563, null), null);
                    final long j2 = j;
                    alertDialog$Builder3.j(c7b.T0(fg6.a0(null, null, 2131749993, Integer.valueOf((int) j))), new td() {
                        @Override
                        public final void r(wd wdVar2, int i13) {
                            m2b m2bVar2 = m2b.this;
                            m2bVar2.getClass();
                            p11 j3 = wdVar2.j(-1, true, true);
                            j3.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(m2bVar2.a).sendRequest(tL_payments_sendStarsForm, new uj3(m2bVar2, j3, wdVar2, tL_starGiftUnique, j2, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    return;
                } else if (tL_error2 != null) {
                    m2bVar.j().g0(tL_error2, false);
                    return;
                } else {
                    return;
                }
            case 6:
                m2b m2bVar2 = (m2b) this.c;
                TLObject tLObject4 = (TLObject) this.f;
                z05[] z05VarArr = (z05[]) this.d;
                Long l = (Long) this.e;
                et9 et9Var = (et9) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    qh7.s1(m2bVar2.a).k4(tL_users_userFull.users, false);
                    qh7.s1(m2bVar2.a).d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        f10.v(fg6.a0(null, null, 2131743339, ai3.s(l.longValue())), new h41(z05VarArr[0].c, m2bVar2.H0), 2131624012, 36);
                        return;
                    } else {
                        et9Var.run();
                        return;
                    }
                }
                z31 Z = m2bVar2.j().Z(tL_error3);
                Z.u = true;
                Z.j();
                return;
            case 7:
                x4b x4bVar = (x4b) this.c;
                List list = (List) this.e;
                lg2 lg2Var = (lg2) this.f;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.h;
                kj0 kj0Var = (kj0) this.b;
                Activity activity = (Activity) this.d;
                if (list.isEmpty()) {
                    ul.e3(new r3b(lg2Var, (byte) 0));
                    return;
                }
                sv8 sv8Var = (sv8) list.get(0);
                if (sv8Var.a() == null) {
                    ul.e3(new r3b(lg2Var, (byte) 1));
                    return;
                }
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                ConnectionsManager.getInstance(x4bVar.a).sendRequest(tL_payments_canPurchaseStore, new po0(sv8Var, kj0Var, (fkc) lg2Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 5));
                return;
            case 8:
                ((boolean[]) this.d)[0] = true;
                ((x4b) this.c).Y((k97) this.e, (TLRPC.InputInvoice) this.f, (TLRPC.TL_payments_paymentFormStars) this.h, new f82((mkc) this.b, (byte) 5));
                return;
            case 9:
                x4b x4bVar2 = (x4b) this.c;
                Runnable runnable = (Runnable) this.d;
                k97 k97Var3 = (k97) this.e;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.f;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.h;
                mkc mkcVar = (mkc) this.b;
                if (!x4bVar2.e) {
                    x4b.c("NO_BALANCE");
                    runnable.run();
                    return;
                }
                x4bVar2.X(k97Var3, inputInvoice, tL_payments_paymentFormStars, runnable, mkcVar);
                return;
            case 10:
                x4b x4bVar3 = (x4b) this.c;
                TLObject tLObject5 = (TLObject) this.f;
                k97 k97Var4 = (k97) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                hp1 hp1Var = (hp1) this.h;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    x4bVar3.X(k97Var4, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, hp1Var, null);
                } else {
                    if (tL_error4 == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error4.text;
                    }
                    x4b.c(str);
                }
                hp1Var.run();
                return;
            case 11:
                n4b n4bVar = (n4b) this.c;
                TLObject tLObject6 = (TLObject) this.f;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                o4b o4bVar = (o4b) this.e;
                mkc mkcVar2 = (mkc) this.h;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                long j3 = n4bVar.b;
                int i13 = n4bVar.a;
                HashMap hashMap4 = n4bVar.h;
                ArrayList arrayList5 = n4bVar.e;
                n4bVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList5.remove(tL_starGiftCollection);
                    arrayList5.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i14 = tL_starGiftCollection2.collection_id;
                    o4bVar.d = i14;
                    hashMap4.put(Integer.valueOf(i14), o4bVar);
                    n4bVar.j();
                    yt7.f(i13).k(235, Long.valueOf(j3), n4bVar);
                    mkcVar2.a(tL_starGiftCollection2);
                    return;
                }
                if (tL_error5 != null && (S = LaunchActivity.S()) != null) {
                    h41.b0(S).g0(tL_error5, false);
                }
                arrayList5.remove(tL_starGiftCollection);
                hashMap4.remove(-1);
                n4bVar.j();
                yt7.f(i13).k(235, Long.valueOf(j3), n4bVar);
                return;
            case 12:
                icb icbVar = (icb) this.c;
                TLObject tLObject7 = (TLObject) this.f;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.h;
                int[] iArr = (int[]) this.b;
                if ((tLObject7 instanceof TLRPC.TL_stickers_suggestedShortName) && (str2 = ((TLRPC.TL_stickers_suggestedShortName) tLObject7).short_name) != null) {
                    editTextBoldCursor.setText(str2);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    icbVar.z0(textView5, editTextBoldCursor.getText().toString(), true);
                } else {
                    z = false;
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), ul.M(4.0f), 0, 0);
                if (!z) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                return;
            case 13:
                odb odbVar = (odb) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                HashSet hashSet = (HashSet) this.b;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) odbVar.e);
                sb.append("{");
                sb.append(odbVar.d);
                sb.append("} preloadCache {");
                sb.append(vdb.k0(arrayList6));
                to9.s("}", sb);
                ArrayList arrayList7 = odbVar.g;
                arrayList7.clear();
                arrayList7.addAll((ArrayList) this.e);
                odbVar.t = false;
                int i15 = odbVar.c;
                qh7.s1(i15).k4((ArrayList) this.f, true);
                qh7.s1(i15).d4((ArrayList) this.h, true);
                if (odbVar.v) {
                    odbVar.v = false;
                    odbVar.y = null;
                    odbVar.j();
                    return;
                }
                odbVar.m.addAll(hashSet);
                odbVar.k.clear();
                for (int i16 = 0; i16 < arrayList6.size(); i16++) {
                    odbVar.t((k97) arrayList6.get(i16), true);
                }
                odbVar.d(false);
                ndb ndbVar = odbVar.y;
                if (ndbVar != null) {
                    ndbVar.a(0);
                    odbVar.y = null;
                }
                yt7.f(i15).k(332, odbVar);
                return;
            case 14:
                ((VideoSource) this.c).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.d, (Integer) this.e, (VideoSource.AspectRatio) this.f, (Integer) this.h, (Integer) this.b);
                return;
            case 15:
                ((WalletEngine2) this.c).lambda$prepareTonConnectTransferPair$8((byte[]) this.h, (g95) this.d, (String) this.e, (g95) this.f, (fkc) this.b);
                return;
            case 16:
                ((WalletEngine2) this.c).lambda$prepareSendNFT$29((String) this.d, (String) this.e, (String) this.f, (byte[]) this.h, (fkc) this.b);
                return;
            default:
                TLObject tLObject8 = (TLObject) this.f;
                qh7 qh7Var = (qh7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                d5d d5dVar = (d5d) this.h;
                t62 t62Var = (t62) this.b;
                ((int[]) this.c)[0] = 0;
                if (tLObject8 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject8;
                    qh7Var.k4(tL_contacts_resolvedPeer.users, false);
                    qh7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = qh7Var.X1(Long.valueOf(ai3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = X1;
                    if (X1 != null) {
                        d5dVar.run();
                        return;
                    }
                }
                t62Var.a(null);
                return;
        }
    }

    public w4a(x4b x4bVar, List list, lg2 lg2Var, TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway, kj0 kj0Var, Activity activity) {
        this.a = (byte) 7;
        this.c = x4bVar;
        this.e = list;
        this.f = lg2Var;
        this.h = tL_inputStorePaymentStarsGiveaway;
        this.b = kj0Var;
        this.d = activity;
    }

    public w4a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = obj6;
    }

    public w4a(Object obj, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.f = tLObject;
        this.d = obj2;
        this.e = obj3;
        this.h = obj4;
        this.b = obj5;
    }

    public w4a(f9a f9aVar, TLRPC.TL_error tL_error, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TLRPC.User user, TwoStepVerificationActivity twoStepVerificationActivity, TLRPC.TL_channels_editCreator tL_channels_editCreator) {
        this.a = (byte) 1;
        this.c = f9aVar;
        this.d = tL_error;
        this.e = tL_inputCheckPasswordSRP;
        this.b = user;
        this.f = twoStepVerificationActivity;
        this.h = tL_channels_editCreator;
    }
}
