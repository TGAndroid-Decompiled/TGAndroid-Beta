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
    private m41 bulletinDelegate;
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
    protected yw5 parentLayout;
    private ui0 previewDelegate;
    private boolean removingFromStack;
    protected krd resourceProvider;
    public ArrayList<si0> sheetsStack;
    protected n4b simpleActionBar;
    private z4b simpleButtonMenuHost;
    private wi0 simpleGlass;
    private w4b simpleMenuOverlay;
    private e simpleMenuOverlayHost;
    public Dialog visibleDialog;
    protected int currentAccount = mfe.w0;
    protected boolean hasOwnBackground = false;
    protected boolean isPaused = true;
    protected boolean inTransitionAnimation = false;
    protected final ea5 glassEngine = new ea5();
    private final krd themedColors = new ze(this, (byte) 1);
    protected t26 mSystemInsets = t26.e;
    protected int classGuid = ConnectionsManager.generateClassGuid();

    public e(Bundle bundle) {
        this.arguments = bundle;
        setBulletinDelegate(new ri0(this, (byte) 0));
    }

    public static boolean hasFullyVisibleSheets(e eVar) {
        n94 v;
        if (eVar != null) {
            if (!eVar.hasShownFullyVisibleSheet()) {
                if ((eVar.getParentLayout() instanceof ActionBarLayout) && (v = ((ActionBarLayout) eVar.getParentLayout()).v()) != null && v.hasShownFullyVisibleSheet()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean hasSheets(e eVar) {
        n94 v;
        if (eVar != null) {
            if (!eVar.hasShownSheet()) {
                if ((eVar.getParentLayout() instanceof ActionBarLayout) && (v = ((ActionBarLayout) eVar.getParentLayout()).v()) != null && v.hasShownSheet()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public void addSheet(si0 si0Var) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        ewb lastStoryViewer = getLastStoryViewer();
        if (lastStoryViewer != null) {
            lastStoryViewer.z0 = si0Var;
            si0Var.m(new pm8(lastStoryViewer, (byte) 3));
        }
        this.sheetsStack.add(si0Var);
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
                si0 si0Var = this.sheetsStack.get(i);
                if (si0Var != null && si0Var.w()) {
                    an.F2(si0Var.d());
                    bVar.addView(si0Var.d());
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
            ((LaunchActivity) parentActivity).H(true, true, true);
        }
    }

    public void clearSheets() {
        ArrayList<si0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.sheetsStack.size() - 1;
            while (true) {
                ArrayList<si0> arrayList2 = this.sheetsStack;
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
                    mk4.g(e, true);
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
                    mk4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            an.F2(n4bVar);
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
        w4b w4bVar = this.simpleMenuOverlay;
        if (w4bVar != null && w4bVar.L) {
            if (z) {
                w4bVar.a(true);
            }
            return true;
        }
        return false;
    }

    public boolean closeSheet() {
        ArrayList<si0> arrayList = this.sheetsStack;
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
        yw5 yw5Var;
        a aVar = new a(context, getResourceProvider());
        qsd.h(ord.m8, this.themedColors, aVar);
        qsd.l(aVar, 3, ord.n8, this.themedColors);
        qsd.a(aVar, ord.t8, this.themedColors, true);
        qsd.l(aVar, 1, ord.p8, this.themedColors);
        qsd.b(aVar, ord.s8, this.themedColors, true);
        if (!this.inPreviewMode && !this.inBubbleMode && ((yw5Var = this.parentLayout) == null || !((ActionBarLayout) yw5Var).W0)) {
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
            if ((getLastSheet() instanceof qy) && getLastSheet().s()) {
                return ((qy) getLastSheet()).O;
            }
            yw5 yw5Var = this.parentLayout;
            if ((yw5Var instanceof ActionBarLayout) && ((ActionBarLayout) yw5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof qy)) {
                qy qyVar = (qy) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
                if (qyVar.s()) {
                    return qyVar.O;
                }
            }
        }
        o oVar = new o(this);
        qy qyVar2 = oVar.O;
        addSheet(qyVar2);
        i01.a(qyVar2);
        return oVar;
    }

    public ewb createOverlayStoryViewer() {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        ewb ewbVar = new ewb(this);
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).b) {
            ewbVar.u1 = true;
        }
        this.sheetsStack.add(ewbVar);
        updateSheetsVisibility();
        return ewbVar;
    }

    public n4b createSimpleActionBar(Context context) {
        yw5 yw5Var;
        n4b n4bVar = new n4b(context, getResourceProvider());
        if (!this.inPreviewMode && !this.inBubbleMode && ((yw5Var = this.parentLayout) == null || !((ActionBarLayout) yw5Var).W0)) {
            return n4bVar;
        }
        n4bVar.setOccupyStatusBar(false);
        return n4bVar;
    }

    public View createView(Context context) {
        return null;
    }

    public boolean d0(MotionEvent motionEvent, boolean z) {
        return isSwipeBackEnabled(motionEvent);
    }

    public void detachSheets() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                si0 si0Var = this.sheetsStack.get(i);
                if (si0Var != null && si0Var.w()) {
                    an.F2(si0Var.d());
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
            mk4.g(e, true);
        }
    }

    public boolean dismissDialogOnPause(Dialog dialog) {
        return true;
    }

    public boolean drawEdgeNavigationBar() {
        return isSupportEdgeToEdge();
    }

    public void dumpCanvas() {
        Typeface typeface = an.a;
    }

    public boolean extendActionMode(Menu menu) {
        return false;
    }

    public void finishFragment() {
        ui0 ui0Var;
        Dialog dialog = this.parentDialog;
        if (dialog != null) {
            dialog.dismiss();
        } else if (this.inPreviewMode && (ui0Var = this.previewDelegate) != null) {
            ((ro3) ((ui9) ui0Var).b).a();
        } else {
            finishFragment(true);
        }
    }

    public void finishPreviewFragment() {
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null) {
            ((ActionBarLayout) yw5Var).t();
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
        if ((getLastSheet() instanceof qy) && getLastSheet().s()) {
            return ((qy) getLastSheet()).O;
        }
        yw5 yw5Var = this.parentLayout;
        if ((yw5Var instanceof ActionBarLayout) && ((ActionBarLayout) yw5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof qy)) {
            qy qyVar = (qy) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
            if (qyVar.s()) {
                return qyVar.O;
            }
            return null;
        }
        return null;
    }

    public tw5 getBackButtonState() {
        a aVar = this.actionBar;
        if (aVar != null) {
            return aVar.getBackButtonState();
        }
        return null;
    }

    public wi0 getBaseSimpleGlass() {
        wi0 wi0Var = this.simpleGlass;
        if (wi0Var == null) {
            wi0 wi0Var2 = new wi0(this.glassEngine, new i6(this, (byte) 3));
            this.simpleGlass = wi0Var2;
            return wi0Var2;
        }
        return wi0Var;
    }

    public int getBottomInset() {
        return this.bottomInset;
    }

    public m41 getBulletinDelegate() {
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

    public b03 getContactsController() {
        return b03.r(getAccountInstance().a);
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

    public cx3 getDownloadController() {
        return cx3.q(getAccountInstance().a);
    }

    public zz3 getEdgeToEdgeSupportMode() {
        if (isSupportEdgeToEdge()) {
            return zz3.b;
        }
        return zz3.a;
    }

    public hk4 getFileLoader() {
        return hk4.I(getAccountInstance().a);
    }

    public boolean getFragmentBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public e getFragmentForAlert(int i) {
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && yw5Var.getFragmentStack().size() > i + 1) {
            return (e) this.parentLayout.getFragmentStack().get((this.parentLayout.getFragmentStack().size() - 2) - i);
        }
        return this;
    }

    public View getFragmentView() {
        return this.fragmentView;
    }

    public h55 getGiftAuctionsController() {
        return h55.c(getAccountInstance().a);
    }

    public boolean getInPassivePreviewMode() {
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) yw5Var;
            if ((actionBarLayout.h && actionBarLayout.N == null) || actionBarLayout.e0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public wn0 getItemOptionsGlassColors() {
        return null;
    }

    public si0 getLastSheet() {
        ArrayList<si0> arrayList = this.sheetsStack;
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

    public ewb getLastStoryViewer() {
        ArrayList<si0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if ((this.sheetsStack.get(size) instanceof ewb) && this.sheetsStack.get(size).s()) {
                    return (ewb) this.sheetsStack.get(size);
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

    public oo9 getListViewForSimpleGlass() {
        return null;
    }

    public lq6 getLocationController() {
        return lq6.f(getAccountInstance().a);
    }

    public MediaController getMediaController() {
        return MediaController.x();
    }

    public q57 getMediaDataController() {
        return q57.e0(getAccountInstance().a);
    }

    public kq7 getMessagesController() {
        return kq7.w1(getAccountInstance().a);
    }

    public at7 getMessagesStorage() {
        return at7.b0(getAccountInstance().a);
    }

    public int getNavigationBarColor() {
        int u0 = ord.u0(ord.U6, getResourceProvider());
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                si0 si0Var = this.sheetsStack.get(i);
                if (si0Var.w()) {
                    u0 = si0Var.e(u0);
                }
            }
        }
        return u0;
    }

    public e38 getNotificationCenter() {
        return e38.f(getAccountInstance().a);
    }

    public c58 getNotificationsController() {
        return c58.n(getAccountInstance().a);
    }

    public SharedPreferences getNotificationsSettings() {
        return getAccountInstance().d();
    }

    public ewb getOrCreateStoryViewer(int i) {
        ewb ewbVar;
        ArrayList<si0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        ewb ewbVar2 = null;
        if (!arrayList.isEmpty() && (w50.g(1, this.sheetsStack) instanceof ewb)) {
            ewbVar = (ewb) w50.g(1, this.sheetsStack);
        } else {
            ewbVar = null;
        }
        if (ewbVar != null && ewbVar.h != i) {
            ewbVar.o(true);
            removeSheet(ewbVar);
        } else {
            ewbVar2 = ewbVar;
        }
        if (ewbVar2 == null) {
            ewb ewbVar3 = new ewb(this);
            yw5 yw5Var = this.parentLayout;
            if (yw5Var != null && ((ActionBarLayout) yw5Var).b) {
                ewbVar3.u1 = true;
            }
            this.sheetsStack.add(ewbVar3);
            updateSheetsVisibility();
            return ewbVar3;
        }
        return ewbVar2;
    }

    public Activity getParentActivity() {
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null) {
            return yw5Var.getParentActivity();
        }
        return null;
    }

    public yw5 getParentLayout() {
        return this.parentLayout;
    }

    public int getPreviewHeight() {
        return -1;
    }

    public krd getResourceProvider() {
        return this.resourceProvider;
    }

    public lga getScrollViewForSimpleGlass() {
        return null;
    }

    public tfa getSecretChatHelper() {
        return tfa.i(getAccountInstance().a);
    }

    public wpa getSendMessagesHelper() {
        return wpa.B(getAccountInstance().a);
    }

    public n4b getSimpleActionBar() {
        return this.simpleActionBar;
    }

    public int getSimpleGlassBackgroundColorKey() {
        return ord.U6;
    }

    public int getSimpleGlassTopInset() {
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null && n4bVar.getOccupyStatusBar()) {
            return Math.max(this.mSystemInsets.b, an.m);
        }
        return this.mSystemInsets.b;
    }

    public w4b getSimpleMenuOverlay() {
        ViewGroup viewGroup;
        e eVar = this.simpleMenuOverlayHost;
        if (eVar != null && eVar.fragmentView != null) {
            return eVar.getSimpleMenuOverlay();
        }
        View view = this.fragmentView;
        if (view instanceof FrameLayout) {
            viewGroup = (ViewGroup) view;
        } else {
            n4b n4bVar = this.simpleActionBar;
            if (n4bVar != null && (n4bVar.getParent() instanceof FrameLayout)) {
                viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            } else {
                return null;
            }
        }
        w4b w4bVar = this.simpleMenuOverlay;
        if (w4bVar == null || w4bVar.getParent() != viewGroup) {
            w4b w4bVar2 = this.simpleMenuOverlay;
            if (w4bVar2 != null) {
                w4bVar2.a(false);
                an.F2(this.simpleMenuOverlay);
            }
            w4b w4bVar3 = new w4b(viewGroup.getContext());
            this.simpleMenuOverlay = w4bVar3;
            viewGroup.addView(w4bVar3, new FrameLayout.LayoutParams(-1, -1));
        }
        return this.simpleMenuOverlay;
    }

    public ArrayList<ssd> getThemeDescriptions() {
        return new ArrayList<>();
    }

    public int getThemedColor(int i) {
        return ord.u0(i, getResourceProvider());
    }

    public Drawable getThemedDrawable(String str) {
        return ord.R0(str);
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
        return ord.W0(str);
    }

    public mfe getUserConfig() {
        return mfe.h(getAccountInstance().a);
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
        ArrayList<si0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean hasShownFullyVisibleSheet() {
        if (hasSheet()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s() && this.sheetsStack.get(size).h()) {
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
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && yw5Var.getLastFragment() == this) {
            return true;
        }
        return false;
    }

    public boolean isLightStatusBar() {
        int v0;
        if (getLastStoryViewer() == null || getLastStoryViewer().K0) {
            if (!hasForceLightStatusBar() || ord.B0().o()) {
                krd resourceProvider = getResourceProvider();
                int i = ord.m8;
                a aVar = this.actionBar;
                if (aVar != null && aVar.D()) {
                    i = ord.q8;
                } else if (this.simpleActionBar != null) {
                    i = ord.U6;
                }
                if (resourceProvider != null) {
                    v0 = resourceProvider.f(i);
                } else {
                    v0 = ord.v0(null, i, true);
                }
                if (gr2.h(v0) <= 0.699999988079071d) {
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
                si0 si0Var = this.sheetsStack.get(i);
                if ((si0Var instanceof ewb) && view == ((ewb) si0Var).s) {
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
                n4b n4bVar = this.simpleActionBar;
                if (n4bVar != null) {
                    title = n4bVar.getTitle();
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
            mk4.g(e, true);
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.H0 = false;
            aVar.X();
            s6 s6Var = aVar.I;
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
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            n4bVar.setEnabled(false);
        }
        if (hasForceLightStatusBar() && !an.S1() && getParentLayout().getLastFragment() == this && getParentActivity() != null && !this.finishing) {
            Activity parentActivity = getParentActivity();
            if (ord.v0(null, ord.m8, false) == -1) {
                z = true;
            } else {
                z = false;
            }
            an.p3(parentActivity, z);
        }
        ArrayList<si0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                si0 si0Var = this.sheetsStack.get(size);
                si0Var.b(false);
                si0Var.a(true);
                this.sheetsStack.remove(size);
            }
        }
    }

    public w9f onInsetsInternal(View view, w9f w9fVar) {
        int i = 0;
        t26 J0 = an.J0(w9fVar, false);
        this.mSystemInsets = J0;
        ViewGroup viewGroup = this.listViewForSimpleGlass;
        if (viewGroup != null) {
            wi0.i(viewGroup, getSimpleGlassTopInset(), this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
        }
        if (this.navigationBarFadeView != null) {
            if (this.mSystemInsets.d < an.M(40.0f)) {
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
        return w9f.b;
    }

    public void onPause() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.H0 = false;
            aVar.X();
            s6 s6Var = aVar.I;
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
        w4b w4bVar = this.simpleMenuOverlay;
        if (w4bVar != null) {
            w4bVar.a(false);
        }
        this.isPaused = true;
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing() && dismissDialogOnPause(this.visibleDialog)) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        if (getLastStoryViewer() != null) {
            ewb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.v1 = true;
            dwb dwbVar = lastStoryViewer.D0;
            if (dwbVar != null) {
                dwbVar.release(null);
                lastStoryViewer.D0 = null;
            }
            if (!cn6.a(lastStoryViewer.E0)) {
                zm6 zm6Var = lastStoryViewer.H0;
                if (zm6Var != null) {
                    zm6Var.e(0L, null);
                }
                ym6 ym6Var = lastStoryViewer.E0;
                if (ym6Var != null) {
                    if (ym6Var.n) {
                        ym6Var.d();
                    } else {
                        ym6Var.h();
                    }
                    lastStoryViewer.E0 = null;
                }
            }
            zv9 zv9Var = lastStoryViewer.x1;
            if (zv9Var != null) {
                zv9Var.b();
            }
            getLastStoryViewer().U();
        }
    }

    public void onRemoveFromParent() {
        ArrayList<si0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            updateSheetsVisibility();
        }
    }

    public void onResume() {
        this.isPaused = false;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.H0 = true;
            aVar.X();
        }
        if (getLastStoryViewer() != null) {
            ewb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.v1 = false;
            if (!o.u().Z && lastStoryViewer.x() != null) {
                lastStoryViewer.x().W0(false);
            }
            zv9 zv9Var = lastStoryViewer.x1;
            if (zv9Var != null) {
                zv9Var.a(false);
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
        oo9 oo9Var;
        View createView = createView(context);
        oo9 listViewForSimpleGlass = getListViewForSimpleGlass();
        lga scrollViewForSimpleGlass = getScrollViewForSimpleGlass();
        if (listViewForSimpleGlass != null) {
            oo9Var = listViewForSimpleGlass;
        } else {
            oo9Var = scrollViewForSimpleGlass;
        }
        this.listViewForSimpleGlass = oo9Var;
        if (oo9Var != null && (createView instanceof FrameLayout)) {
            wi0 baseSimpleGlass = getBaseSimpleGlass();
            View view = this.simpleActionBar;
            if (view == null) {
                view = this.actionBar;
            }
            if (listViewForSimpleGlass != null) {
                baseSimpleGlass.j((FrameLayout) createView, listViewForSimpleGlass, view, this.resourceProvider);
            } else if (scrollViewForSimpleGlass != null) {
                FrameLayout frameLayout = (FrameLayout) createView;
                krd krdVar = this.resourceProvider;
                baseSimpleGlass.n = frameLayout;
                baseSimpleGlass.o = scrollViewForSimpleGlass;
                baseSimpleGlass.p = new vi0(scrollViewForSimpleGlass, frameLayout, (byte) 0);
                ea5 ea5Var = baseSimpleGlass.a;
                ea5Var.getClass();
                scrollViewForSimpleGlass.P.add(new y95(ea5Var, scrollViewForSimpleGlass));
                z95 z95Var = new z95(ea5Var);
                ArrayList arrayList = scrollViewForSimpleGlass.N;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    scrollViewForSimpleGlass.N = arrayList;
                }
                if (!arrayList.contains(z95Var)) {
                    scrollViewForSimpleGlass.N.add(z95Var);
                }
                scrollViewForSimpleGlass.setClipToPadding(false);
                baseSimpleGlass.l(frameLayout, view, krdVar);
            }
            if (useFadeDrawableForActionBar() && view != null) {
                view.setBackground(baseSimpleGlass.b(view));
            }
            wi0.i(this.listViewForSimpleGlass, getSimpleGlassTopInset(), this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
            if (drawEdgeNavigationBar()) {
                View view2 = new View(context);
                this.navigationBarFadeView = view2;
                view2.setBackground(baseSimpleGlass.d(view2));
                FrameLayout.LayoutParams e = tzg.e(-1, 0, 80);
                e.height = this.mSystemInsets.d;
                ((FrameLayout) createView).addView(this.navigationBarFadeView, e);
            }
        }
        onViewCreated(createView);
        return createView;
    }

    public boolean presentFragment(e eVar, boolean z, boolean z2) {
        yw5 yw5Var;
        if (allowPresentFragment() && (yw5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) yw5Var;
            actionBarLayout.getClass();
            vw5 vw5Var = new vw5(eVar);
            vw5Var.b = z;
            vw5Var.c = z2;
            vw5Var.d = true;
            vw5Var.e = false;
            vw5Var.f = null;
            if (actionBarLayout.R(vw5Var)) {
                return true;
            }
        }
        return false;
    }

    public boolean presentFragmentAsPreview(e eVar) {
        yw5 yw5Var;
        if (allowPresentFragment() && (yw5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) yw5Var;
            actionBarLayout.getClass();
            vw5 vw5Var = new vw5(eVar);
            vw5Var.e = true;
            if (actionBarLayout.R(vw5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean presentFragmentAsPreviewWithMenu(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        yw5 yw5Var;
        if (allowPresentFragment() && (yw5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) yw5Var;
            actionBarLayout.getClass();
            vw5 vw5Var = new vw5(eVar);
            vw5Var.e = true;
            vw5Var.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
            if (actionBarLayout.R(vw5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void removeSelfFromStack(boolean z) {
        yw5 yw5Var;
        if (!this.isFinished && (yw5Var = this.parentLayout) != null) {
            Dialog dialog = this.parentDialog;
            if (dialog != null) {
                dialog.dismiss();
            } else {
                ((ActionBarLayout) yw5Var).c0(this, z);
            }
        }
    }

    public void removeSheet(si0 si0Var) {
        ArrayList<si0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(si0Var);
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
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) yw5Var;
            actionBarLayout.b1 = true;
            Runnable runnable = actionBarLayout.e;
            if (runnable != null && actionBarLayout.d == null) {
                an.r(runnable);
                actionBarLayout.e.run();
                actionBarLayout.e = null;
            }
        }
    }

    public void setBulletinDelegate(m41 m41Var) {
        this.bulletinDelegate = m41Var;
    }

    public void setCurrentAccount(int i) {
        if (this.fragmentView == null) {
            this.currentAccount = i;
        } else {
            dld.b("trying to set current account when fragment UI already created");
        }
    }

    public void setFinishing(boolean z) {
        this.finishing = z;
    }

    public void setFragmentPanTranslationOffset(int i) {
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null) {
            yw5Var.setFragmentPanTranslationOffset(i);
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
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            n4bVar.setOccupyStatusBar(!this.inPreviewMode);
        }
    }

    public void setKeyboardHeightFromParent(int i) {
        if (this.sheetsStack != null) {
            for (int i2 = 0; i2 < this.sheetsStack.size(); i2++) {
                si0 si0Var = this.sheetsStack.get(i2);
                if (si0Var != null) {
                    si0Var.g(i);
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
            if (an.B(i) >= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            an.m3(parentActivity, z);
            yw5 yw5Var = this.parentLayout;
            if (yw5Var != null) {
                yw5Var.setNavigationBarColor(i);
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
            ea5 ea5Var = this.glassEngine;
            RectF rectF2 = ea5Var.e;
            if (rectF == null) {
                if (!rectF2.isEmpty()) {
                    rectF2.setEmpty();
                    ea5Var.f = true;
                }
            } else if (!rectF2.equals(rectF)) {
                rectF2.set(rectF);
                ea5Var.f = true;
            }
            this.simpleGlass.k = runnable;
        }
    }

    public void setParentLayout(yw5 yw5Var) {
        boolean z;
        yw5 yw5Var2;
        boolean z2;
        ViewGroup viewGroup;
        if (this.parentLayout != yw5Var) {
            this.parentLayout = yw5Var;
            if (yw5Var != null && ((ActionBarLayout) yw5Var).f) {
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
                        mk4.g(e, true);
                    }
                }
                yw5 yw5Var3 = this.parentLayout;
                if (yw5Var3 != null && yw5Var3.getView().getContext() != this.fragmentView.getContext()) {
                    this.fragmentView = null;
                    clearSheets();
                }
            }
            if (this.actionBar != null) {
                yw5 yw5Var4 = this.parentLayout;
                if (yw5Var4 != null && yw5Var4.getView().getContext() != this.actionBar.getContext()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a aVar = this.actionBar;
                if ((aVar.O || z2) && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                    try {
                        viewGroup.removeViewInLayout(this.actionBar);
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                    }
                }
                if (z2) {
                    this.actionBar = null;
                }
            }
            if (this.simpleActionBar != null && (yw5Var2 = this.parentLayout) != null && yw5Var2.getView().getContext() != this.simpleActionBar.getContext()) {
                an.F2(this.simpleActionBar);
                this.simpleActionBar = null;
            }
            if (this.parentLayout != null && useSimpleActionBar()) {
                if (this.simpleActionBar == null) {
                    n4b createSimpleActionBar = createSimpleActionBar(this.parentLayout.getView().getContext());
                    this.simpleActionBar = createSimpleActionBar;
                    createSimpleActionBar.setMenuOverlayProvider(new pi0(this, (byte) 0));
                    return;
                }
                return;
            }
            yw5 yw5Var5 = this.parentLayout;
            if (yw5Var5 != null && this.actionBar == null) {
                a createActionBar = createActionBar(yw5Var5.getView().getContext());
                this.actionBar = createActionBar;
                if (createActionBar != null) {
                    createActionBar.x0 = this;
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

    public void setPreviewDelegate(ui0 ui0Var) {
        this.previewDelegate = ui0Var;
    }

    public void setRemovingFromStack(boolean z) {
        this.removingFromStack = z;
    }

    public void setResourceProvider(krd krdVar) {
        this.resourceProvider = krdVar;
    }

    public void setSimpleMenuOverlayHost(e eVar) {
        this.simpleMenuOverlayHost = eVar;
    }

    public void setTitleOverlayText(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.T(str, i, runnable);
        }
    }

    public void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar != null && aVar.O) {
            setTitleOverlayText(str, i, runnable);
        }
    }

    public void setVisibleDialog(Dialog dialog) {
        this.visibleDialog = dialog;
    }

    public void setupBulletinGlass(q51 q51Var) {
        float f;
        u41 u41Var = q51Var.e;
        if (this.simpleGlass != null && this.fragmentView != null && u41Var != null && u41Var.canHaveGlassBackground()) {
            final eo0 c = this.simpleGlass.c.c(u41Var, null, false);
            c.q(r1g.c(getResourceProvider()));
            if (q51Var.l) {
                f = 24.0f;
            } else {
                f = 16.0f;
            }
            c.s(an.M(f));
            u41Var.setGlassBackground(c, new Runnable() {
                @Override
                public final void run() {
                    ea5 ea5Var = e.this.glassEngine;
                    ArrayList arrayList = ea5Var.c;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((da5) arrayList.get(size)).b == c && ((da5) arrayList.remove(size)).i) {
                            ea5Var.f = true;
                        }
                    }
                }
            });
        }
    }

    public boolean shouldOverrideSlideTransition(boolean z, boolean z2) {
        return false;
    }

    public yw5[] showAsSheet(e eVar, ti0 ti0Var) {
        if (getParentActivity() == null) {
            return null;
        }
        yw5[] yw5VarArr = {new sw5(getParentActivity(), new tg0(r8, (byte) 1))};
        yw5VarArr[0].setIsSheet(true);
        LaunchActivity.N1.T.add(yw5VarArr[0]);
        eVar.onTransitionAnimationStart(true, false);
        d dVar = new d(getParentActivity(), eVar.getResourceProvider(), ti0Var, eVar.isSupportEdgeToEdge(), eVar, yw5VarArr, r8);
        d01[] d01VarArr = {dVar};
        if (ti0Var != null) {
            dVar.o0(false);
            d01VarArr[0].W0 = ti0Var.a;
        }
        d01 d01Var = d01VarArr[0];
        eVar.parentDialog = d01Var;
        d01Var.T0 = true;
        d01Var.show();
        return yw5VarArr;
    }

    public Dialog showDialog(Dialog dialog, boolean z, DialogInterface.OnDismissListener onDismissListener) {
        yw5 yw5Var;
        if (dialog != null && (yw5Var = this.parentLayout) != null && !((ActionBarLayout) yw5Var).z()) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) this.parentLayout;
            if (!actionBarLayout.U && (z || !actionBarLayout.i())) {
                ArrayList<si0> arrayList = this.sheetsStack;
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
                    mk4.g(e, true);
                }
                try {
                    this.visibleDialog = dialog;
                    dialog.setCanceledOnTouchOutside(true);
                    this.visibleDialog.setOnDismissListener(new bh(this, onDismissListener, (byte) 2));
                    this.visibleDialog.show();
                    return this.visibleDialog;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
            }
        }
        return null;
    }

    public boolean showSimpleMenu(View view, RectF rectF, int i, int i2, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, Runnable runnable) {
        w4b simpleMenuOverlay;
        if (this.simpleGlass != null && this.simpleActionBar != null && view.isAttachedToWindow() && view.getWidth() > 0 && (simpleMenuOverlay = getSimpleMenuOverlay()) != null) {
            if (simpleMenuOverlay.L) {
                return true;
            }
            z4b z4bVar = this.simpleButtonMenuHost;
            if (z4bVar == null) {
                z4bVar = new z4b(simpleMenuOverlay, this.simpleGlass, getResourceProvider());
                this.simpleButtonMenuHost = z4bVar;
            }
            z4b z4bVar2 = z4bVar;
            if (!z4bVar.f) {
                z4bVar.e = view;
            }
            boolean z2 = z4bVar2.f;
            if (!z2) {
                z4bVar2.n = z;
            }
            if (!z2) {
                z4bVar2.r = rectF;
                z4bVar2.s = i;
                z4bVar2.w = i2;
            }
            simpleMenuOverlay.setOnClosed(runnable);
            simpleMenuOverlay.h(this.simpleButtonMenuHost, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
            return true;
        }
        return false;
    }

    public void startActivityForResult(Intent intent, int i) {
        ActionBarLayout actionBarLayout;
        Activity activity;
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && (activity = (actionBarLayout = (ActionBarLayout) yw5Var).U0) != null) {
            if (actionBarLayout.d0) {
                AnimatorSet animatorSet = actionBarLayout.O;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    actionBarLayout.O = null;
                }
                if (actionBarLayout.I0 != null) {
                    actionBarLayout.I();
                } else if (actionBarLayout.J0 != null) {
                    actionBarLayout.L();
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
                si0 si0Var = this.sheetsStack.get(i);
                boolean z = true;
                if (i != this.sheetsStack.size() - 1 || !this.isFullyVisible) {
                    z = false;
                }
                si0Var.b(z);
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
        yw5 yw5Var;
        if (this.isFinished || (yw5Var = this.parentLayout) == null) {
            return false;
        }
        this.finishing = true;
        ((ActionBarLayout) yw5Var).k(z, false);
        return true;
    }

    public boolean presentFragment(e eVar, boolean z) {
        yw5 yw5Var;
        return allowPresentFragment() && (yw5Var = this.parentLayout) != null && ((ActionBarLayout) yw5Var).T(eVar, z);
    }

    public boolean presentFragment(e eVar) {
        yw5 yw5Var;
        return allowPresentFragment() && (yw5Var = this.parentLayout) != null && ((ActionBarLayout) yw5Var).S(eVar);
    }

    public boolean presentFragment(vw5 vw5Var) {
        yw5 yw5Var;
        return allowPresentFragment() && (yw5Var = this.parentLayout) != null && ((ActionBarLayout) yw5Var).R(vw5Var);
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

    public ewb getOrCreateStoryViewer() {
        ArrayList<si0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        ewb ewbVar = (arrayList.isEmpty() || !(w50.g(1, this.sheetsStack) instanceof ewb)) ? null : (ewb) w50.g(1, this.sheetsStack);
        if (ewbVar == null) {
            ewbVar = new ewb(this);
            yw5 yw5Var = this.parentLayout;
            if (yw5Var != null && ((ActionBarLayout) yw5Var).b) {
                ewbVar.u1 = true;
            }
            this.sheetsStack.add(ewbVar);
            updateSheetsVisibility();
        }
        return ewbVar;
    }

    public boolean showSimpleMenu(View view, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, Runnable runnable) {
        return showSimpleMenu(view, null, 0, 0, actionBarPopupWindow$ActionBarPopupWindowLayout, z, runnable);
    }

    public void showSimpleMenu(View view, y66 y66Var, boolean z) {
        showSimpleMenu(view, y66Var, z, 0, 0);
    }

    public void showSimpleMenu(View view, y66 y66Var, boolean z, int i, int i2) {
        ViewGroup viewGroup = y66Var.H;
        if ((viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) && showSimpleMenu(view, null, i, i2, (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup, z, null)) {
            y66Var.p = new qi0(this, (byte) 0);
        } else {
            y66Var.c0();
        }
    }

    public yw5[] showAsSheet(e eVar) {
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
