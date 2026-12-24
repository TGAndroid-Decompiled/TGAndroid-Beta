package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.PhotoViewer;
public abstract class z12 extends t04 {
    public de1 i2;
    public final ChatActivityEnterView j2;

    public z12(ChatActivityEnterView chatActivityEnterView, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.j2 = chatActivityEnterView;
    }

    @Override
    public final void F() {
        a22 a22Var = this.j2.R3;
        if (a22Var != null) {
            a22Var.l1();
        }
    }

    @Override
    public final void G() {
        a22 a22Var = this.j2.R3;
        if (a22Var != null) {
            a22Var.c();
        }
    }

    public final void K(Uri uri, String str) {
        boolean z;
        yx1 yx1Var = this.j2.H3;
        if (yx1Var != null && yx1Var.B()) {
            z = true;
        } else {
            z = false;
        }
        Utilities.e.b(new jr1(this, uri, cn.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), z), (byte) 9));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        yx1 yx1Var = chatActivityEnterView.H3;
        if (yx1Var != null && yx1Var.getParentActivity() != null) {
            a27 a27Var = (a27) arrayList.get(0);
            if (chatActivityEnterView.r3) {
                cn.x1(this);
                cn.h3(new x12(this, arrayList, file, (byte) 0), 100L);
                return;
            }
            PhotoViewer.r0().U1(null, yx1Var, chatActivityEnterView.N4);
            PhotoViewer.r0().p1(arrayList, 0, 2, false, new y12(this, a27Var, file), chatActivityEnterView.H3);
        }
    }

    public final void M(oo4 oo4Var, boolean z, int i, int i2) {
        fi7 threadMessage;
        fi7 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        yx1 yx1Var = chatActivityEnterView.H3;
        fk7 fk7Var = chatActivityEnterView.P0;
        pna pnaVar = null;
        if (fk7Var != null) {
            fk7Var.f(true);
            chatActivityEnterView.P0 = null;
        }
        nx1 nx1Var = chatActivityEnterView.N3;
        if (nx1Var != null && yx1Var != null && nx1Var.f) {
            yx1Var.Fc();
            return;
        }
        w26 w26Var = (w26) oo4Var.b;
        boolean hasMimeType = w26Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.V;
        if (hasMimeType) {
            Uri b = w26Var.b();
            long j = chatActivityEnterView.I3;
            fi7 fi7Var = chatActivityEnterView.L3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            nx1 nx1Var2 = chatActivityEnterView.N3;
            if (yx1Var != null) {
                pnaVar = yx1Var.e7();
            }
            eqa.S(k5Var, null, null, b, null, "image/gif", j, fi7Var, threadMessage2, null, nx1Var2, z, oo4Var, pnaVar);
        } else {
            Uri b2 = w26Var.b();
            long j2 = chatActivityEnterView.I3;
            fi7 fi7Var2 = chatActivityEnterView.L3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            if (yx1Var != null) {
                pnaVar = yx1Var.e7();
            }
            eqa.X(k5Var, b2, j2, fi7Var2, threadMessage, oo4Var, null, z, 0, pnaVar);
        }
        a22 a22Var = chatActivityEnterView.R3;
        if (a22Var != null) {
            a22Var.p(null, true, i, i2, 0L);
        }
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z12.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override
    public final h8c getResourcesProvider() {
        return this.j2.N4;
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        yx1 yx1Var = chatActivityEnterView.H3;
        if (yx1Var != null) {
            yx1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.H0(menu);
        }
    }

    @Override
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection == null) {
            return null;
        }
        try {
            float f = ChatActivityEnterView.s9;
            if (chatActivityEnterView.T2 != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !chatActivityEnterView.o9) {
                v14.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            } else {
                v14.b(editorInfo, null);
            }
            return eef.a(onCreateInputConnection, editorInfo, new af1(this, (byte) 15));
        } catch (Throwable th) {
            tk4.g(th, true);
            return onCreateInputConnection;
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (getMeasuredWidth() == 0 && getMeasuredHeight() == 0) {
            z = true;
        } else {
            z = false;
        }
        ChatActivityEnterView chatActivityEnterView = this.j2;
        chatActivityEnterView.W = z;
        super.onMeasure(i, i2);
        if (chatActivityEnterView.W) {
            int lineCount = getLineCount();
            chatActivityEnterView.a0 = lineCount;
            if (lineCount > 2 && !TextUtils.isEmpty(getText().toString().trim())) {
                z2 = true;
            } else {
                z2 = false;
            }
            chatActivityEnterView.j2(z2);
            if (chatActivityEnterView.a0 <= 2 || TextUtils.isEmpty(getText().toString().trim())) {
                z3 = false;
            }
            chatActivityEnterView.q2(z3);
        }
        chatActivityEnterView.W = false;
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        a22 a22Var = this.j2.R3;
        if (a22Var != null) {
            a22Var.C();
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        g76 g76Var;
        w02 w02Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.j2;
        a22 a22Var = chatActivityEnterView.R3;
        if (a22Var != null) {
            a22Var.n();
        }
        vz1 vz1Var = chatActivityEnterView.U0;
        if (vz1Var != null) {
            if (chatActivityEnterView.H3 != null && (w02Var = chatActivityEnterView.I0) != null && w02Var.getSelectionEnd() != chatActivityEnterView.I0.getSelectionStart()) {
                z = true;
            } else {
                z = false;
            }
            if (vz1Var.x != z) {
                vz1Var.x = z;
                vz1Var.invalidate();
            }
            if (!z && (g76Var = chatActivityEnterView.Q8) != null) {
                g76Var.v();
                chatActivityEnterView.Q8 = null;
            }
        }
    }

    @Override
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ChatActivityEnterView chatActivityEnterView = this.j2;
            chatActivityEnterView.P2 = true;
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("image/*") && chatActivityEnterView.T2 == null) {
                K(primaryClip.getItemAt(0).getUri(), primaryClip.getDescription().getMimeType(0));
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        if (!chatActivityEnterView.w4 && chatActivityEnterView.t4 == null) {
            if (!chatActivityEnterView.D0 && !chatActivityEnterView.Y0()) {
                de1 de1Var = this.i2;
                if (de1Var == null) {
                    de1Var = new de1(this);
                    this.i2 = de1Var;
                    de1Var.h = new Runnable(this) {
                        public final z12 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            z12 z12Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = z12Var.j2;
                                    float f = ChatActivityEnterView.s9;
                                    chatActivityEnterView2.p2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = z12Var.j2;
                                    chatActivityEnterView3.d4 = false;
                                    chatActivityEnterView3.v1();
                                    return;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                de1Var.i = false;
                de1Var.c = 0;
                de1Var.a(rectF);
                return this.i2.b(motionEvent);
            } else if (chatActivityEnterView.Z0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.f2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    requestFocus();
                }
                if (cn.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                chatActivityEnterView.o2(i, 0, true, true);
                if (chatActivityEnterView.r4) {
                    chatActivityEnterView.g2(false, true, false, true);
                    chatActivityEnterView.d4 = true;
                    cn.h3(new Runnable(this) {
                        public final z12 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            z12 z12Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = z12Var.j2;
                                    float f = ChatActivityEnterView.s9;
                                    chatActivityEnterView2.p2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = z12Var.j2;
                                    chatActivityEnterView3.d4 = false;
                                    chatActivityEnterView3.v1();
                                    return;
                            }
                        }
                    }, 200L);
                    return true;
                }
                chatActivityEnterView.v1();
                return true;
            } else {
                try {
                    return super.onTouchEvent(motionEvent);
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        if (!chatActivityEnterView.D0 && !chatActivityEnterView.Y0()) {
            return false;
        }
        return super.requestFocus(i, rect);
    }

    @Override
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = cn.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        i6b i6bVar = this.j2.e2;
        if (i6bVar.getForeground() != null) {
            i6bVar.invalidateDrawable(i6bVar.getForeground());
        }
    }
}
