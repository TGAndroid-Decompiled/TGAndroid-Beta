package org.telegram.ui.ActionBar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
public abstract class e {
    protected a actionBar;
    protected Bundle arguments;
    private int bottomInset;
    private x21 bulletinDelegate;
    protected boolean finishing;
    protected boolean fragmentBeginToShow;
    public View fragmentView;
    private Runnable fullyVisibleListener;
    protected boolean inBubbleMode;
    protected boolean inMenuMode;
    protected boolean inPreviewMode;
    public boolean isFinished;
    private boolean isFullyVisible;
    private ViewGroup listViewForSimpleGlass;
    protected View navigationBarFadeView;
    protected Dialog parentDialog;
    protected tr5 parentLayout;
    private lh0 previewDelegate;
    private boolean removingFromStack;
    protected k0c resourceProvider;
    public ArrayList<jh0> sheetsStack;
    protected dxa simpleActionBar;
    private pxa simpleButtonMenuHost;
    private oh0 simpleGlass;
    private mxa simpleMenuOverlay;
    private e simpleMenuOverlayHost;
    public Dialog visibleDialog;
    protected int currentAccount = znc.t0;
    protected boolean hasOwnBackground = false;
    protected boolean isPaused = true;
    protected boolean inTransitionAnimation = false;
    protected final x45 glassEngine = new x45();
    private final k0c themedColors = new zd(this, (byte) 1);
    protected hx5 mSystemInsets = hx5.e;
    protected int classGuid = ConnectionsManager.generateClassGuid();

    public e(Bundle bundle) {
        this.arguments = bundle;
        setBulletinDelegate(new ih0(this, (byte) 0));
    }

    public static boolean hasFullyVisibleSheets(e eVar) {
        r54 u;
        if (eVar != null) {
            if (!eVar.hasShownFullyVisibleSheet()) {
                if ((eVar.getParentLayout() instanceof ActionBarLayout) && (u = ((ActionBarLayout) eVar.getParentLayout()).u()) != null && u.hasShownFullyVisibleSheet()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean hasSheets(e eVar) {
        r54 u;
        if (eVar != null) {
            if (!eVar.hasShownSheet()) {
                if ((eVar.getParentLayout() instanceof ActionBarLayout) && (u = ((ActionBarLayout) eVar.getParentLayout()).u()) != null && u.hasShownSheet()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public boolean W(MotionEvent motionEvent, boolean z) {
        return isSwipeBackEnabled(motionEvent);
    }

    public void addSheet(jh0 jh0Var) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        qob lastStoryViewer = getLastStoryViewer();
        if (lastStoryViewer != null) {
            lastStoryViewer.w0 = jh0Var;
            jh0Var.n(new fg8(lastStoryViewer, (byte) 3));
        }
        this.sheetsStack.add(jh0Var);
        updateSheetsVisibility();
    }

    public boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return true;
    }

    public boolean allowPresentFragment() {
        return true;
    }

    public void attachSheets(b bVar) {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                jh0 jh0Var = this.sheetsStack.get(i);
                if (jh0Var != null && jh0Var.w()) {
                    bm.F2(jh0Var.d());
                    bVar.addView(jh0Var.d());
                }
            }
        }
    }

    public boolean canBeginSlide() {
        return true;
    }

    public void checkSystemBarColors() {
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            ((LaunchActivity) parentActivity).I(true, true, true);
        }
    }

    public void clearSheets() {
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.sheetsStack.size() - 1;
            while (true) {
                ArrayList<jh0> arrayList2 = this.sheetsStack;
                if (size >= 0) {
                    arrayList2.get(size).a(true);
                    size--;
                } else {
                    arrayList2.clear();
                    return;
                }
            }
        }
    }

    public void clearViews() {
        View view = this.fragmentView;
        if (view != null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                try {
                    onRemoveFromParent();
                    viewGroup.removeViewInLayout(this.fragmentView);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
            this.fragmentView = null;
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            ViewGroup viewGroup2 = (ViewGroup) aVar.getParent();
            if (viewGroup2 != null) {
                try {
                    viewGroup2.removeViewInLayout(this.actionBar);
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null) {
            bm.F2(dxaVar);
            this.simpleActionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    public boolean clipsScrimUnderOccluders() {
        return false;
    }

    public boolean closeLastFragment() {
        return false;
    }

    public boolean closeOpenMenuOverlay(boolean z) {
        mxa mxaVar = this.simpleMenuOverlay;
        if (mxaVar != null && mxaVar.I) {
            if (z) {
                mxaVar.a(true);
            }
            return true;
        }
        return false;
    }

    public boolean closeSheet() {
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s()) {
                    this.sheetsStack.get(size).p();
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public a createActionBar(Context context) {
        tr5 tr5Var;
        a aVar = new a(context, getResourceProvider());
        r1c.h(p0c.m8, this.themedColors, aVar);
        r1c.l(aVar, 3, p0c.n8, this.themedColors);
        r1c.a(aVar, p0c.t8, this.themedColors, true);
        r1c.l(aVar, 1, p0c.p8, this.themedColors);
        r1c.b(aVar, p0c.s8, this.themedColors, true);
        if (!this.inPreviewMode && !this.inBubbleMode && ((tr5Var = this.parentLayout) == null || !((ActionBarLayout) tr5Var).T0)) {
            return aVar;
        }
        aVar.setOccupyStatusBar(false);
        return aVar;
    }

    public o createArticleViewer(boolean z) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        if (!z) {
            if ((getLastSheet() instanceof px) && getLastSheet().s()) {
                return ((px) getLastSheet()).L;
            }
            tr5 tr5Var = this.parentLayout;
            if ((tr5Var instanceof ActionBarLayout) && ((ActionBarLayout) tr5Var).u() != null && (((ActionBarLayout) this.parentLayout).u().getLastSheet() instanceof px)) {
                px pxVar = (px) ((ActionBarLayout) this.parentLayout).u().getLastSheet();
                if (pxVar.s()) {
                    return pxVar.L;
                }
            }
        }
        o oVar = new o(this);
        px pxVar2 = oVar.L;
        addSheet(pxVar2);
        xy0.a(pxVar2);
        return oVar;
    }

    public qob createOverlayStoryViewer() {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        qob qobVar = new qob(this);
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).b) {
            qobVar.r1 = true;
        }
        this.sheetsStack.add(qobVar);
        updateSheetsVisibility();
        return qobVar;
    }

    public dxa createSimpleActionBar(Context context) {
        tr5 tr5Var;
        dxa dxaVar = new dxa(context, getResourceProvider());
        if (!this.inPreviewMode && !this.inBubbleMode && ((tr5Var = this.parentLayout) == null || !((ActionBarLayout) tr5Var).T0)) {
            return dxaVar;
        }
        dxaVar.setOccupyStatusBar(false);
        return dxaVar;
    }

    public View createView(Context context) {
        return null;
    }

    public void detachSheets() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                jh0 jh0Var = this.sheetsStack.get(i);
                if (jh0Var != null && jh0Var.w()) {
                    bm.F2(jh0Var.d());
                }
            }
        }
    }

    public void dismissCurrentDialog() {
        Dialog dialog = this.visibleDialog;
        if (dialog == null) {
            return;
        }
        try {
            dialog.dismiss();
            this.visibleDialog = null;
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public boolean dismissDialogOnPause(Dialog dialog) {
        return true;
    }

    public boolean drawEdgeNavigationBar() {
        return isSupportEdgeToEdge();
    }

    public void dumpCanvas() {
        Typeface typeface = bm.a;
    }

    public boolean extendActionMode(Menu menu) {
        return false;
    }

    public void finishFragment() {
        lh0 lh0Var;
        Dialog dialog = this.parentDialog;
        if (dialog != null) {
            dialog.dismiss();
        } else if (this.inPreviewMode && (lh0Var = this.previewDelegate) != null) {
            ((fl3) ((gh9) lh0Var).b).a();
        } else {
            finishFragment(true);
        }
    }

    public void finishPreviewFragment() {
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null) {
            ((ActionBarLayout) tr5Var).s();
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.currentAccount);
    }

    public a getActionBar() {
        return this.actionBar;
    }

    public Bundle getArguments() {
        return this.arguments;
    }

    public o getArticleViewer() {
        if ((getLastSheet() instanceof px) && getLastSheet().s()) {
            return ((px) getLastSheet()).L;
        }
        tr5 tr5Var = this.parentLayout;
        if ((tr5Var instanceof ActionBarLayout) && ((ActionBarLayout) tr5Var).u() != null && (((ActionBarLayout) this.parentLayout).u().getLastSheet() instanceof px)) {
            px pxVar = (px) ((ActionBarLayout) this.parentLayout).u().getLastSheet();
            if (pxVar.s()) {
                return pxVar.L;
            }
            return null;
        }
        return null;
    }

    public or5 getBackButtonState() {
        a aVar = this.actionBar;
        if (aVar != null) {
            return aVar.getBackButtonState();
        }
        return null;
    }

    public oh0 getBaseSimpleGlass() {
        oh0 oh0Var = this.simpleGlass;
        if (oh0Var == null) {
            oh0 oh0Var2 = new oh0(this.glassEngine, new i6(this, (byte) 3));
            this.simpleGlass = oh0Var2;
            return oh0Var2;
        }
        return oh0Var;
    }

    public int getBottomInset() {
        return this.bottomInset;
    }

    public x21 getBulletinDelegate() {
        return this.bulletinDelegate;
    }

    public FrameLayout getBulletinLayoutContainer() {
        return getLayoutContainer();
    }

    public int getClassGuid() {
        return this.classGuid;
    }

    public ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(getAccountInstance().a);
    }

    public yx2 getContactsController() {
        return yx2.r(getAccountInstance().a);
    }

    public Context getContext() {
        return getParentActivity();
    }

    public int getCurrentAccount() {
        return this.currentAccount;
    }

    public Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        return null;
    }

    public ot3 getDownloadController() {
        return ot3.q(getAccountInstance().a);
    }

    public lw3 getEdgeToEdgeSupportMode() {
        if (isSupportEdgeToEdge()) {
            return lw3.b;
        }
        return lw3.a;
    }

    public uf4 getFileLoader() {
        return uf4.I(getAccountInstance().a);
    }

    public boolean getFragmentBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public e getFragmentForAlert(int i) {
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && tr5Var.getFragmentStack().size() > i + 1) {
            return (e) this.parentLayout.getFragmentStack().get((this.parentLayout.getFragmentStack().size() - 2) - i);
        }
        return this;
    }

    public View getFragmentView() {
        return this.fragmentView;
    }

    public l05 getGiftAuctionsController() {
        return l05.c(getAccountInstance().a);
    }

    public boolean getInPassivePreviewMode() {
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) tr5Var;
            if ((actionBarLayout.h && actionBarLayout.K == null) || actionBarLayout.b0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public im0 getItemOptionsGlassColors() {
        return null;
    }

    public jh0 getLastSheet() {
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s()) {
                    return this.sheetsStack.get(size);
                }
            }
            return null;
        }
        return null;
    }

    public qob getLastStoryViewer() {
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if ((this.sheetsStack.get(size) instanceof qob) && this.sheetsStack.get(size).s()) {
                    return (qob) this.sheetsStack.get(size);
                }
            }
            return null;
        }
        return null;
    }

    public FrameLayout getLayoutContainer() {
        View view = this.fragmentView;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof FrameLayout) {
                return (FrameLayout) parent;
            }
            return null;
        }
        return null;
    }

    public bi9 getListViewForSimpleGlass() {
        return null;
    }

    public qk6 getLocationController() {
        return qk6.f(getAccountInstance().a);
    }

    public MediaController getMediaController() {
        return MediaController.y();
    }

    public uz6 getMediaDataController() {
        return uz6.e0(getAccountInstance().a);
    }

    public pk7 getMessagesController() {
        return pk7.u1(getAccountInstance().a);
    }

    public en7 getMessagesStorage() {
        return en7.a0(getAccountInstance().a);
    }

    public int getNavigationBarColor() {
        int u0 = p0c.u0(p0c.U6, getResourceProvider());
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                jh0 jh0Var = this.sheetsStack.get(i);
                if (jh0Var.w()) {
                    u0 = jh0Var.e(u0);
                }
            }
        }
        return u0;
    }

    public xw7 getNotificationCenter() {
        return xw7.f(getAccountInstance().a);
    }

    public vy7 getNotificationsController() {
        return vy7.n(getAccountInstance().a);
    }

    public SharedPreferences getNotificationsSettings() {
        return getAccountInstance().d();
    }

    public qob getOrCreateStoryViewer(int i) {
        qob qobVar;
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        qob qobVar2 = null;
        if (!arrayList.isEmpty() && (o40.h(1, this.sheetsStack) instanceof qob)) {
            qobVar = (qob) o40.h(1, this.sheetsStack);
        } else {
            qobVar = null;
        }
        if (qobVar != null && qobVar.h != i) {
            qobVar.o(true);
            removeSheet(qobVar);
        } else {
            qobVar2 = qobVar;
        }
        if (qobVar2 == null) {
            qob qobVar3 = new qob(this);
            tr5 tr5Var = this.parentLayout;
            if (tr5Var != null && ((ActionBarLayout) tr5Var).b) {
                qobVar3.r1 = true;
            }
            this.sheetsStack.add(qobVar3);
            updateSheetsVisibility();
            return qobVar3;
        }
        return qobVar2;
    }

    public Activity getParentActivity() {
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null) {
            return tr5Var.getParentActivity();
        }
        return null;
    }

    public tr5 getParentLayout() {
        return this.parentLayout;
    }

    public int getPreviewHeight() {
        return -1;
    }

    public k0c getResourceProvider() {
        return this.resourceProvider;
    }

    public h9a getScrollViewForSimpleGlass() {
        return null;
    }

    public q8a getSecretChatHelper() {
        return q8a.i(getAccountInstance().a);
    }

    public pia getSendMessagesHelper() {
        return pia.B(getAccountInstance().a);
    }

    public dxa getSimpleActionBar() {
        return this.simpleActionBar;
    }

    public int getSimpleGlassBackgroundColorKey() {
        return p0c.U6;
    }

    public int getSimpleGlassTopInset() {
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null && dxaVar.getOccupyStatusBar()) {
            return Math.max(this.mSystemInsets.b, bm.m);
        }
        return this.mSystemInsets.b;
    }

    public mxa getSimpleMenuOverlay() {
        ViewGroup viewGroup;
        e eVar = this.simpleMenuOverlayHost;
        if (eVar != null && eVar.fragmentView != null) {
            return eVar.getSimpleMenuOverlay();
        }
        View view = this.fragmentView;
        if (view instanceof FrameLayout) {
            viewGroup = (ViewGroup) view;
        } else {
            dxa dxaVar = this.simpleActionBar;
            if (dxaVar != null && (dxaVar.getParent() instanceof FrameLayout)) {
                viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            } else {
                return null;
            }
        }
        mxa mxaVar = this.simpleMenuOverlay;
        if (mxaVar == null || mxaVar.getParent() != viewGroup) {
            mxa mxaVar2 = this.simpleMenuOverlay;
            if (mxaVar2 != null) {
                mxaVar2.a(false);
                bm.F2(this.simpleMenuOverlay);
            }
            mxa mxaVar3 = new mxa(viewGroup.getContext());
            this.simpleMenuOverlay = mxaVar3;
            viewGroup.addView(mxaVar3, new FrameLayout.LayoutParams(-1, -1));
        }
        return this.simpleMenuOverlay;
    }

    public ArrayList<t1c> getThemeDescriptions() {
        return new ArrayList<>();
    }

    public int getThemedColor(int i) {
        return p0c.u0(i, getResourceProvider());
    }

    public Drawable getThemedDrawable(String str) {
        return p0c.Q0(str);
    }

    public Paint getThemedPaint(String str) {
        Paint paint;
        if (getResourceProvider() != null) {
            paint = getResourceProvider().c(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return p0c.V0(str);
    }

    public znc getUserConfig() {
        return znc.h(getAccountInstance().a);
    }

    public Dialog getVisibleDialog() {
        return this.visibleDialog;
    }

    public boolean hasForceLightStatusBar() {
        return false;
    }

    public boolean hasOwnBackground() {
        return this.hasOwnBackground;
    }

    public boolean hasSheet() {
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean hasShownFullyVisibleSheet() {
        if (hasSheet()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s() && this.sheetsStack.get(size).i()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean hasShownSheet() {
        if (hasSheet()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean hasStoryViewer() {
        if (getLastStoryViewer() != null) {
            return true;
        }
        return false;
    }

    public boolean hideKeyboardOnShow() {
        return true;
    }

    public boolean isActionBarCrossfadeEnabled() {
        if (this.actionBar != null) {
            return true;
        }
        return false;
    }

    public boolean isBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public boolean isBotView(View view) {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                this.sheetsStack.get(i);
            }
        }
        return false;
    }

    public boolean isFinishing() {
        return this.finishing;
    }

    public boolean isInBubbleMode() {
        return this.inBubbleMode;
    }

    public boolean isInPreviewMode() {
        return this.inPreviewMode;
    }

    public boolean isLastFragment() {
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && tr5Var.getLastFragment() == this) {
            return true;
        }
        return false;
    }

    public boolean isLightStatusBar() {
        int v0;
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            if (!hasForceLightStatusBar() || p0c.B0().o()) {
                k0c resourceProvider = getResourceProvider();
                int i = p0c.m8;
                a aVar = this.actionBar;
                if (aVar != null && aVar.C()) {
                    i = p0c.q8;
                } else if (this.simpleActionBar != null) {
                    i = p0c.U6;
                }
                if (resourceProvider != null) {
                    v0 = resourceProvider.f(i);
                } else {
                    v0 = p0c.v0(null, i, true);
                }
                if (fp2.h(v0) <= 0.699999988079071d) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public boolean isPaused() {
        return this.isPaused;
    }

    public boolean isRemovingFromStack() {
        return this.removingFromStack;
    }

    public boolean isStoryViewer(View view) {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                jh0 jh0Var = this.sheetsStack.get(i);
                if ((jh0Var instanceof qob) && view == ((qob) jh0Var).s) {
                    return true;
                }
            }
        }
        return false;
    }

    @Deprecated
    public boolean isSupportEdgeToEdge() {
        return false;
    }

    public boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return true;
    }

    public void movePreviewFragment(float r4) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ActionBar.e.movePreviewFragment(float):void");
    }

    public boolean needDelayOpenAnimation() {
        return false;
    }

    public boolean onBackPressed(boolean z) {
        if (closeOpenMenuOverlay(z)) {
            return false;
        }
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
            }
            return false;
        }
        return true;
    }

    public void onBecomeFullyHidden() {
        this.isFullyVisible = false;
        updateSheetsVisibility();
    }

    public void onBecomeFullyVisible() {
        String title;
        this.isFullyVisible = true;
        if (((AccessibilityManager) org.telegram.messenger.a.b.getSystemService("accessibility")).isEnabled()) {
            a actionBar = getActionBar();
            if (actionBar == null) {
                dxa dxaVar = this.simpleActionBar;
                if (dxaVar != null) {
                    title = dxaVar.getTitle();
                }
            } else {
                title = actionBar.getTitle();
            }
            if (!TextUtils.isEmpty(title)) {
                setParentActivityTitle(title);
            }
        }
        Runnable runnable = this.fullyVisibleListener;
        if (runnable != null) {
            this.fullyVisibleListener = null;
            runnable.run();
        }
        updateSheetsVisibility();
        checkSystemBarColors();
    }

    public void onBeginSlide() {
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing()) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = false;
            aVar.V();
            s6 s6Var = aVar.F;
            if (s6Var != null) {
                int childCount = s6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = s6Var.getChildAt(i);
                    if (childAt instanceof t7) {
                        ((t7) childAt).p();
                    }
                }
            }
        }
    }

    public AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        return null;
    }

    public boolean onFragmentCreate() {
        return true;
    }

    public void onFragmentDestroy() {
        boolean z;
        getConnectionsManager().cancelRequestsForGuid(this.classGuid);
        getMessagesStorage().k(this.classGuid);
        this.isFinished = true;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setEnabled(false);
        }
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null) {
            dxaVar.setEnabled(false);
        }
        if (hasForceLightStatusBar() && !bm.S1() && getParentLayout().getLastFragment() == this && getParentActivity() != null && !this.finishing) {
            Activity parentActivity = getParentActivity();
            if (p0c.v0(null, p0c.m8, false) == -1) {
                z = true;
            } else {
                z = false;
            }
            bm.o3(parentActivity, z);
        }
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                jh0 jh0Var = this.sheetsStack.get(size);
                jh0Var.b(false);
                jh0Var.a(true);
                this.sheetsStack.remove(size);
            }
        }
    }

    public bhd onInsetsInternal(View view, bhd bhdVar) {
        int i = 0;
        hx5 J0 = bm.J0(bhdVar, false);
        this.mSystemInsets = J0;
        ViewGroup viewGroup = this.listViewForSimpleGlass;
        if (viewGroup != null) {
            oh0.i(viewGroup, getSimpleGlassTopInset(), this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
        }
        if (this.navigationBarFadeView != null) {
            if (this.mSystemInsets.d < bm.M(40.0f)) {
                i = 8;
            }
            this.navigationBarFadeView.getLayoutParams().height = this.mSystemInsets.d;
            this.navigationBarFadeView.setVisibility(i);
        }
        int i2 = J0.a;
        int i3 = J0.b;
        int i4 = J0.c;
        int i5 = J0.d;
        this.bottomInset = i5;
        onInsets(i2, i3, i4, i5);
        return bhd.b;
    }

    public void onPause() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = false;
            aVar.V();
            s6 s6Var = aVar.F;
            if (s6Var != null) {
                int childCount = s6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = s6Var.getChildAt(i);
                    if (childAt instanceof t7) {
                        ((t7) childAt).p();
                    }
                }
            }
        }
        mxa mxaVar = this.simpleMenuOverlay;
        if (mxaVar != null) {
            mxaVar.a(false);
        }
        this.isPaused = true;
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing() && dismissDialogOnPause(this.visibleDialog)) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (getLastStoryViewer() != null) {
            qob lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = true;
            pob pobVar = lastStoryViewer.A0;
            if (pobVar != null) {
                pobVar.release(null);
                lastStoryViewer.A0 = null;
            }
            if (!ih6.a(lastStoryViewer.B0)) {
                fh6 fh6Var = lastStoryViewer.E0;
                if (fh6Var != null) {
                    fh6Var.e(0L, null);
                }
                eh6 eh6Var = lastStoryViewer.B0;
                if (eh6Var != null) {
                    if (eh6Var.n) {
                        eh6Var.d();
                    } else {
                        eh6Var.h();
                    }
                    lastStoryViewer.B0 = null;
                }
            }
            lp9 lp9Var = lastStoryViewer.u1;
            if (lp9Var != null) {
                lp9Var.b();
            }
            getLastStoryViewer().U();
        }
    }

    public void onRemoveFromParent() {
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            updateSheetsVisibility();
        }
    }

    public void onResume() {
        this.isPaused = false;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = true;
            aVar.V();
        }
        if (getLastStoryViewer() != null) {
            qob lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = false;
            if (!o.u().W && lastStoryViewer.x() != null) {
                lastStoryViewer.x().W0(false);
            }
            lp9 lp9Var = lastStoryViewer.u1;
            if (lp9Var != null) {
                lp9Var.a(false);
            }
            getLastStoryViewer().U();
        }
    }

    public void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.inTransitionAnimation = false;
    }

    public void onTransitionAnimationStart(boolean z, boolean z2) {
        this.inTransitionAnimation = true;
        if (z) {
            this.fragmentBeginToShow = true;
        }
    }

    public void onViewCreated(View view) {
        this.glassEngine.i(view);
    }

    public View performCreateView(Context context) {
        bi9 bi9Var;
        View createView = createView(context);
        bi9 listViewForSimpleGlass = getListViewForSimpleGlass();
        h9a scrollViewForSimpleGlass = getScrollViewForSimpleGlass();
        if (listViewForSimpleGlass != null) {
            bi9Var = listViewForSimpleGlass;
        } else {
            bi9Var = scrollViewForSimpleGlass;
        }
        this.listViewForSimpleGlass = bi9Var;
        if (bi9Var != null && (createView instanceof FrameLayout)) {
            oh0 baseSimpleGlass = getBaseSimpleGlass();
            View view = this.simpleActionBar;
            if (view == null) {
                view = this.actionBar;
            }
            if (listViewForSimpleGlass != null) {
                baseSimpleGlass.j((FrameLayout) createView, listViewForSimpleGlass, view, this.resourceProvider);
            } else if (scrollViewForSimpleGlass != null) {
                FrameLayout frameLayout = (FrameLayout) createView;
                k0c k0cVar = this.resourceProvider;
                baseSimpleGlass.n = frameLayout;
                baseSimpleGlass.o = scrollViewForSimpleGlass;
                baseSimpleGlass.p = new nh0(scrollViewForSimpleGlass, frameLayout, (byte) 0);
                x45 x45Var = baseSimpleGlass.a;
                x45Var.getClass();
                scrollViewForSimpleGlass.M.add(new r45(x45Var, scrollViewForSimpleGlass));
                s45 s45Var = new s45(x45Var);
                ArrayList arrayList = scrollViewForSimpleGlass.K;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    scrollViewForSimpleGlass.K = arrayList;
                }
                if (!arrayList.contains(s45Var)) {
                    scrollViewForSimpleGlass.K.add(s45Var);
                }
                scrollViewForSimpleGlass.setClipToPadding(false);
                baseSimpleGlass.l(frameLayout, view, k0cVar);
            }
            if (useFadeDrawableForActionBar() && view != null) {
                view.setBackground(baseSimpleGlass.b(view));
            }
            oh0.i(this.listViewForSimpleGlass, getSimpleGlassTopInset(), this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
            if (drawEdgeNavigationBar()) {
                View view2 = new View(context);
                this.navigationBarFadeView = view2;
                view2.setBackground(baseSimpleGlass.d(view2));
                FrameLayout.LayoutParams e = n6f.e(-1, 0, 80);
                e.height = this.mSystemInsets.d;
                ((FrameLayout) createView).addView(this.navigationBarFadeView, e);
            }
        }
        onViewCreated(createView);
        return createView;
    }

    public boolean presentFragment(e eVar, boolean z, boolean z2) {
        tr5 tr5Var;
        if (allowPresentFragment() && (tr5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) tr5Var;
            actionBarLayout.getClass();
            qr5 qr5Var = new qr5(eVar);
            qr5Var.b = z;
            qr5Var.c = z2;
            qr5Var.d = true;
            qr5Var.e = false;
            qr5Var.f = null;
            if (actionBarLayout.Q(qr5Var)) {
                return true;
            }
        }
        return false;
    }

    public boolean presentFragmentAsPreview(e eVar) {
        tr5 tr5Var;
        if (allowPresentFragment() && (tr5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) tr5Var;
            actionBarLayout.getClass();
            qr5 qr5Var = new qr5(eVar);
            qr5Var.e = true;
            if (actionBarLayout.Q(qr5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean presentFragmentAsPreviewWithMenu(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        tr5 tr5Var;
        if (allowPresentFragment() && (tr5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) tr5Var;
            actionBarLayout.getClass();
            qr5 qr5Var = new qr5(eVar);
            qr5Var.e = true;
            qr5Var.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
            if (actionBarLayout.Q(qr5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void removeSelfFromStack(boolean z) {
        tr5 tr5Var;
        if (!this.isFinished && (tr5Var = this.parentLayout) != null) {
            Dialog dialog = this.parentDialog;
            if (dialog != null) {
                dialog.dismiss();
            } else {
                ((ActionBarLayout) tr5Var).b0(this, z);
            }
        }
    }

    public void removeSheet(jh0 jh0Var) {
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(jh0Var);
        updateSheetsVisibility();
    }

    public void resetFragment() {
        if (this.isFinished) {
            clearViews();
            this.isFinished = false;
            this.finishing = false;
        }
    }

    public void resumeDelayedFragmentAnimation() {
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) tr5Var;
            actionBarLayout.Y0 = true;
            Runnable runnable = actionBarLayout.e;
            if (runnable != null && actionBarLayout.d == null) {
                bm.r(runnable);
                actionBarLayout.e.run();
                actionBarLayout.e = null;
            }
        }
    }

    public void setBulletinDelegate(x21 x21Var) {
        this.bulletinDelegate = x21Var;
    }

    public void setCurrentAccount(int i) {
        if (this.fragmentView == null) {
            this.currentAccount = i;
        } else {
            cub.b("trying to set current account when fragment UI already created");
        }
    }

    public void setFinishing(boolean z) {
        this.finishing = z;
    }

    public void setFragmentPanTranslationOffset(int i) {
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null) {
            tr5Var.setFragmentPanTranslationOffset(i);
        }
    }

    public void setFragmentView(View view) {
        this.fragmentView = view;
    }

    public void setHasOwnBackground(boolean z) {
        this.hasOwnBackground = z;
    }

    public void setInBubbleMode(boolean z) {
        this.inBubbleMode = z;
    }

    public void setInMenuMode(boolean z) {
        this.inMenuMode = z;
    }

    public void setInPreviewMode(boolean z) {
        this.inPreviewMode = z;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setOccupyStatusBar(!z);
        }
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null) {
            dxaVar.setOccupyStatusBar(!this.inPreviewMode);
        }
    }

    public void setKeyboardHeightFromParent(int i) {
        if (this.sheetsStack != null) {
            for (int i2 = 0; i2 < this.sheetsStack.size(); i2++) {
                jh0 jh0Var = this.sheetsStack.get(i2);
                if (jh0Var != null) {
                    jh0Var.g(i);
                }
            }
        }
    }

    public void setNavigationBarColor(int i) {
        boolean z;
        if (!isSupportEdgeToEdge()) {
            Activity parentActivity = getParentActivity();
            if (parentActivity instanceof LaunchActivity) {
                ((LaunchActivity) parentActivity).E0(i);
            } else if (parentActivity != null) {
                Window window = parentActivity.getWindow();
                if (Build.VERSION.SDK_INT >= 26 && window != null) {
                    window.getNavigationBarColor();
                }
            }
            if (bm.B(i) >= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            bm.l3(parentActivity, z);
            tr5 tr5Var = this.parentLayout;
            if (tr5Var != null) {
                tr5Var.setNavigationBarColor(i);
            }
        }
    }

    public void setParentActivityTitle(CharSequence charSequence) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            parentActivity.setTitle(charSequence);
        }
    }

    public void setParentFragment(e eVar) {
        setParentLayout(eVar.parentLayout);
        this.fragmentView = createView(this.parentLayout.getView().getContext());
    }

    public void setParentGlass(RectF rectF, Runnable runnable) {
        if (this.simpleGlass != null) {
            x45 x45Var = this.glassEngine;
            RectF rectF2 = x45Var.e;
            if (rectF == null) {
                if (!rectF2.isEmpty()) {
                    rectF2.setEmpty();
                    x45Var.f = true;
                }
            } else if (!rectF2.equals(rectF)) {
                rectF2.set(rectF);
                x45Var.f = true;
            }
            this.simpleGlass.k = runnable;
        }
    }

    public void setParentLayout(tr5 tr5Var) {
        boolean z;
        tr5 tr5Var2;
        boolean z2;
        ViewGroup viewGroup;
        if (this.parentLayout != tr5Var) {
            this.parentLayout = tr5Var;
            if (tr5Var != null && ((ActionBarLayout) tr5Var).f) {
                z = true;
            } else {
                z = false;
            }
            this.inBubbleMode = z;
            View view = this.fragmentView;
            if (view != null) {
                ViewGroup viewGroup2 = (ViewGroup) view.getParent();
                if (viewGroup2 != null) {
                    try {
                        onRemoveFromParent();
                        viewGroup2.removeViewInLayout(this.fragmentView);
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                tr5 tr5Var3 = this.parentLayout;
                if (tr5Var3 != null && tr5Var3.getView().getContext() != this.fragmentView.getContext()) {
                    this.fragmentView = null;
                    clearSheets();
                }
            }
            if (this.actionBar != null) {
                tr5 tr5Var4 = this.parentLayout;
                if (tr5Var4 != null && tr5Var4.getView().getContext() != this.actionBar.getContext()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a aVar = this.actionBar;
                if ((aVar.L || z2) && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                    try {
                        viewGroup.removeViewInLayout(this.actionBar);
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                    }
                }
                if (z2) {
                    this.actionBar = null;
                }
            }
            if (this.simpleActionBar != null && (tr5Var2 = this.parentLayout) != null && tr5Var2.getView().getContext() != this.simpleActionBar.getContext()) {
                bm.F2(this.simpleActionBar);
                this.simpleActionBar = null;
            }
            if (this.parentLayout != null && useSimpleActionBar()) {
                if (this.simpleActionBar == null) {
                    dxa createSimpleActionBar = createSimpleActionBar(this.parentLayout.getView().getContext());
                    this.simpleActionBar = createSimpleActionBar;
                    createSimpleActionBar.setMenuOverlayProvider(new gh0(this, (byte) 0));
                    return;
                }
                return;
            }
            tr5 tr5Var5 = this.parentLayout;
            if (tr5Var5 != null && this.actionBar == null) {
                a createActionBar = createActionBar(tr5Var5.getView().getContext());
                this.actionBar = createActionBar;
                if (createActionBar != null) {
                    createActionBar.u0 = this;
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.isPaused == z) {
            return;
        }
        if (z) {
            onPause();
        } else {
            onResume();
        }
    }

    public void setPreviewDelegate(lh0 lh0Var) {
        this.previewDelegate = lh0Var;
    }

    public void setRemovingFromStack(boolean z) {
        this.removingFromStack = z;
    }

    public void setResourceProvider(k0c k0cVar) {
        this.resourceProvider = k0cVar;
    }

    public void setSimpleMenuOverlayHost(e eVar) {
        this.simpleMenuOverlayHost = eVar;
    }

    public void setTitleOverlayText(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.R(str, i, runnable);
        }
    }

    public void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar != null && aVar.L) {
            setTitleOverlayText(str, i, runnable);
        }
    }

    public void setVisibleDialog(Dialog dialog) {
        this.visibleDialog = dialog;
    }

    public void setupBulletinGlass(b41 b41Var) {
        float f;
        f31 f31Var = b41Var.e;
        if (this.simpleGlass != null && this.fragmentView != null && f31Var != null && f31Var.canHaveGlassBackground()) {
            final qm0 c = this.simpleGlass.c.c(f31Var, null, false);
            c.q(v7e.c(getResourceProvider()));
            if (b41Var.l) {
                f = 24.0f;
            } else {
                f = 16.0f;
            }
            c.s(bm.M(f));
            f31Var.setGlassBackground(c, new Runnable() {
                @Override
                public final void run() {
                    x45 x45Var = e.this.glassEngine;
                    ArrayList arrayList = x45Var.c;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((w45) arrayList.get(size)).b == c && ((w45) arrayList.remove(size)).i) {
                            x45Var.f = true;
                        }
                    }
                }
            });
        }
    }

    public boolean shouldOverrideSlideTransition(boolean z, boolean z2) {
        return false;
    }

    public tr5[] showAsSheet(e eVar, kh0 kh0Var) {
        if (getParentActivity() == null) {
            return null;
        }
        tr5[] tr5VarArr = {new nr5(getParentActivity(), new m0(r8, (byte) 29))};
        tr5VarArr[0].setIsSheet(true);
        LaunchActivity.L1.Q.add(tr5VarArr[0]);
        eVar.onTransitionAnimationStart(true, false);
        d dVar = new d(getParentActivity(), eVar.getResourceProvider(), kh0Var, eVar.isSupportEdgeToEdge(), eVar, tr5VarArr, r8);
        ry0[] ry0VarArr = {dVar};
        if (kh0Var != null) {
            dVar.n0(false);
            ry0VarArr[0].T0 = kh0Var.a;
        }
        ry0 ry0Var = ry0VarArr[0];
        eVar.parentDialog = ry0Var;
        ry0Var.Q0 = true;
        ry0Var.show();
        return tr5VarArr;
    }

    public Dialog showDialog(Dialog dialog, boolean z, DialogInterface.OnDismissListener onDismissListener) {
        tr5 tr5Var;
        if (dialog != null && (tr5Var = this.parentLayout) != null && !((ActionBarLayout) tr5Var).y()) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) this.parentLayout;
            if (!actionBarLayout.R && (z || !actionBarLayout.h())) {
                ArrayList<jh0> arrayList = this.sheetsStack;
                if (arrayList != null) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (this.sheetsStack.get(size).s() && this.sheetsStack.get(size).t(dialog)) {
                            return dialog;
                        }
                    }
                }
                try {
                    Dialog dialog2 = this.visibleDialog;
                    if (dialog2 != null) {
                        dialog2.dismiss();
                        this.visibleDialog = null;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                try {
                    this.visibleDialog = dialog;
                    dialog.setCanceledOnTouchOutside(true);
                    this.visibleDialog.setOnDismissListener(new bg(this, onDismissListener, (byte) 2));
                    this.visibleDialog.show();
                    return this.visibleDialog;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
            }
        }
        return null;
    }

    public boolean showSimpleMenu(View view, RectF rectF, int i, int i2, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, Runnable runnable) {
        mxa simpleMenuOverlay;
        if (this.simpleGlass != null && this.simpleActionBar != null && view.isAttachedToWindow() && view.getWidth() > 0 && (simpleMenuOverlay = getSimpleMenuOverlay()) != null) {
            if (simpleMenuOverlay.I) {
                return true;
            }
            pxa pxaVar = this.simpleButtonMenuHost;
            if (pxaVar == null) {
                pxaVar = new pxa(simpleMenuOverlay, this.simpleGlass, getResourceProvider());
                this.simpleButtonMenuHost = pxaVar;
            }
            pxa pxaVar2 = pxaVar;
            if (!pxaVar.f) {
                pxaVar.e = view;
            }
            boolean z2 = pxaVar2.f;
            if (!z2) {
                pxaVar2.n = z;
            }
            if (!z2) {
                pxaVar2.r = rectF;
                pxaVar2.s = i;
                pxaVar2.w = i2;
            }
            simpleMenuOverlay.setOnClosed(runnable);
            simpleMenuOverlay.f(this.simpleButtonMenuHost, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
            return true;
        }
        return false;
    }

    public void startActivityForResult(Intent intent, int i) {
        ActionBarLayout actionBarLayout;
        Activity activity;
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && (activity = (actionBarLayout = (ActionBarLayout) tr5Var).R0) != null) {
            if (actionBarLayout.a0) {
                AnimatorSet animatorSet = actionBarLayout.L;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    actionBarLayout.L = null;
                }
                if (actionBarLayout.F0 != null) {
                    actionBarLayout.H();
                } else if (actionBarLayout.G0 != null) {
                    actionBarLayout.K();
                }
                actionBarLayout.s.invalidate();
            }
            if (intent != null) {
                activity.startActivityForResult(intent, i);
            }
        }
    }

    public void updateSheetsVisibility() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                jh0 jh0Var = this.sheetsStack.get(i);
                boolean z = true;
                if (i != this.sheetsStack.size() - 1 || !this.isFullyVisible) {
                    z = false;
                }
                jh0Var.b(z);
            }
        }
    }

    public boolean useFadeDrawableForActionBar() {
        return true;
    }

    public boolean useSimpleActionBar() {
        return false;
    }

    public void whenFullyVisible(Runnable runnable) {
        this.fullyVisibleListener = runnable;
    }

    public void removeSelfFromStack() {
        removeSelfFromStack(false);
    }

    public void onBottomSheetCreated() {
    }

    public void onFragmentClosed() {
    }

    public void onLowMemory() {
    }

    public void onPanTransitionEnd() {
    }

    public void onPanTransitionStart() {
    }

    public void onPreviewOpenAnimationEnd() {
    }

    public void onThemeColorsChanged() {
    }

    public void onUserLeaveHint() {
    }

    public void saveKeyboardPositionBeforeTransition() {
    }

    public void addThemeColorKeys(HashSet<Integer> hashSet) {
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onDialogDismiss(Dialog dialog) {
    }

    public void onPanTranslationUpdate(float f) {
    }

    public void restoreSelfArgs(Bundle bundle) {
    }

    public void saveSelfArgs(Bundle bundle) {
    }

    public void setPreviewOpenedProgress(float f) {
    }

    public void setPreviewReplaceProgress(float f) {
    }

    public boolean finishFragment(boolean z) {
        tr5 tr5Var;
        if (this.isFinished || (tr5Var = this.parentLayout) == null) {
            return false;
        }
        this.finishing = true;
        ((ActionBarLayout) tr5Var).j(z, false);
        return true;
    }

    public boolean presentFragment(e eVar, boolean z) {
        tr5 tr5Var;
        return allowPresentFragment() && (tr5Var = this.parentLayout) != null && ((ActionBarLayout) tr5Var).S(eVar, z);
    }

    public boolean presentFragment(e eVar) {
        tr5 tr5Var;
        return allowPresentFragment() && (tr5Var = this.parentLayout) != null && ((ActionBarLayout) tr5Var).R(eVar);
    }

    public boolean presentFragment(qr5 qr5Var) {
        tr5 tr5Var;
        return allowPresentFragment() && (tr5Var = this.parentLayout) != null && ((ActionBarLayout) tr5Var).Q(qr5Var);
    }

    public void onSlideProgress(boolean z, float f) {
    }

    public void onTransitionAnimationProgress(boolean z, float f) {
    }

    public void prepareFragmentToSlide(boolean z, boolean z2) {
    }

    public void onActivityResultFragment(int i, int i2, Intent intent) {
    }

    public void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
    }

    public qob getOrCreateStoryViewer() {
        ArrayList<jh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        qob qobVar = (arrayList.isEmpty() || !(o40.h(1, this.sheetsStack) instanceof qob)) ? null : (qob) o40.h(1, this.sheetsStack);
        if (qobVar == null) {
            qobVar = new qob(this);
            tr5 tr5Var = this.parentLayout;
            if (tr5Var != null && ((ActionBarLayout) tr5Var).b) {
                qobVar.r1 = true;
            }
            this.sheetsStack.add(qobVar);
            updateSheetsVisibility();
        }
        return qobVar;
    }

    public boolean showSimpleMenu(View view, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, Runnable runnable) {
        return showSimpleMenu(view, null, 0, 0, actionBarPopupWindow$ActionBarPopupWindowLayout, z, runnable);
    }

    public void showSimpleMenu(View view, g16 g16Var, boolean z) {
        showSimpleMenu(view, g16Var, z, 0, 0);
    }

    public void showSimpleMenu(View view, g16 g16Var, boolean z, int i, int i2) {
        ViewGroup viewGroup = g16Var.H;
        if ((viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) && showSimpleMenu(view, null, i, i2, (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup, z, null)) {
            g16Var.p = new hh0(this, (byte) 0);
        } else {
            g16Var.c0();
        }
    }

    public tr5[] showAsSheet(e eVar) {
        return showAsSheet(eVar, null);
    }

    public Dialog showDialog(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        return showDialog(dialog, false, onDismissListener);
    }

    public Dialog showDialog(Dialog dialog) {
        return showDialog(dialog, false, null);
    }

    public void onInsets(int i, int i2, int i3, int i4) {
    }
}
