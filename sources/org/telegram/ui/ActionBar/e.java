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
    private s31 bulletinDelegate;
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
    protected aw5 parentLayout;
    private wh0 previewDelegate;
    private boolean removingFromStack;
    protected f6c resourceProvider;
    public ArrayList<uh0> sheetsStack;
    protected z2b simpleActionBar;
    private l3b simpleButtonMenuHost;
    private zh0 simpleGlass;
    private i3b simpleMenuOverlay;
    private e simpleMenuOverlayHost;
    public Dialog visibleDialog;
    protected int currentAccount = ztc.w0;
    protected boolean hasOwnBackground = false;
    protected boolean isPaused = true;
    protected boolean inTransitionAnimation = false;
    protected final b95 glassEngine = new b95();
    private final f6c themedColors = new ae(this, (byte) 1);
    protected u16 mSystemInsets = u16.e;
    protected int classGuid = ConnectionsManager.generateClassGuid();

    public e(Bundle bundle) {
        this.arguments = bundle;
        setBulletinDelegate(new th0(this, (byte) 0));
    }

    public static boolean hasFullyVisibleSheets(e eVar) {
        m84 u;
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
        m84 u;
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

    public void addSheet(uh0 uh0Var) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        kub lastStoryViewer = getLastStoryViewer();
        if (lastStoryViewer != null) {
            lastStoryViewer.z0 = uh0Var;
            uh0Var.m(new hl8(lastStoryViewer, (byte) 3));
        }
        this.sheetsStack.add(uh0Var);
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
                uh0 uh0Var = this.sheetsStack.get(i);
                if (uh0Var != null && uh0Var.w()) {
                    cm.E2(uh0Var.d());
                    bVar.addView(uh0Var.d());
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
            ((LaunchActivity) parentActivity).G(true, true, true);
        }
    }

    public void clearSheets() {
        ArrayList<uh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.sheetsStack.size() - 1;
            while (true) {
                ArrayList<uh0> arrayList2 = this.sheetsStack;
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
                    pj4.g(e, true);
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
                    pj4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            cm.E2(z2bVar);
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
        i3b i3bVar = this.simpleMenuOverlay;
        if (i3bVar != null && i3bVar.L) {
            if (z) {
                i3bVar.a(true);
            }
            return true;
        }
        return false;
    }

    public boolean closeSheet() {
        ArrayList<uh0> arrayList = this.sheetsStack;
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
        aw5 aw5Var;
        a aVar = new a(context, getResourceProvider());
        m7c.h(j6c.m8, this.themedColors, aVar);
        m7c.l(aVar, 3, j6c.n8, this.themedColors);
        m7c.a(aVar, j6c.t8, this.themedColors, true);
        m7c.l(aVar, 1, j6c.p8, this.themedColors);
        m7c.b(aVar, j6c.s8, this.themedColors, true);
        if (!this.inPreviewMode && !this.inBubbleMode && ((aw5Var = this.parentLayout) == null || !((ActionBarLayout) aw5Var).W0)) {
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
            if ((getLastSheet() instanceof rx) && getLastSheet().s()) {
                return ((rx) getLastSheet()).O;
            }
            aw5 aw5Var = this.parentLayout;
            if ((aw5Var instanceof ActionBarLayout) && ((ActionBarLayout) aw5Var).u() != null && (((ActionBarLayout) this.parentLayout).u().getLastSheet() instanceof rx)) {
                rx rxVar = (rx) ((ActionBarLayout) this.parentLayout).u().getLastSheet();
                if (rxVar.s()) {
                    return rxVar.O;
                }
            }
        }
        o oVar = new o(this);
        rx rxVar2 = oVar.O;
        addSheet(rxVar2);
        pz0.a(rxVar2);
        return oVar;
    }

    public kub createOverlayStoryViewer() {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        kub kubVar = new kub(this);
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).b) {
            kubVar.u1 = true;
        }
        this.sheetsStack.add(kubVar);
        updateSheetsVisibility();
        return kubVar;
    }

    public z2b createSimpleActionBar(Context context) {
        aw5 aw5Var;
        z2b z2bVar = new z2b(context, getResourceProvider());
        if (!this.inPreviewMode && !this.inBubbleMode && ((aw5Var = this.parentLayout) == null || !((ActionBarLayout) aw5Var).W0)) {
            return z2bVar;
        }
        z2bVar.setOccupyStatusBar(false);
        return z2bVar;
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
                uh0 uh0Var = this.sheetsStack.get(i);
                if (uh0Var != null && uh0Var.w()) {
                    cm.E2(uh0Var.d());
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
            pj4.g(e, true);
        }
    }

    public boolean dismissDialogOnPause(Dialog dialog) {
        return true;
    }

    public boolean drawEdgeNavigationBar() {
        return isSupportEdgeToEdge();
    }

    public void dumpCanvas() {
        Typeface typeface = cm.a;
    }

    public boolean extendActionMode(Menu menu) {
        return false;
    }

    public void finishFragment() {
        wh0 wh0Var;
        Dialog dialog = this.parentDialog;
        if (dialog != null) {
            dialog.dismiss();
        } else if (this.inPreviewMode && (wh0Var = this.previewDelegate) != null) {
            ((tn3) ((dp9) wh0Var).b).a();
        } else {
            finishFragment(true);
        }
    }

    public void finishPreviewFragment() {
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null) {
            ((ActionBarLayout) aw5Var).s();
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
        if ((getLastSheet() instanceof rx) && getLastSheet().s()) {
            return ((rx) getLastSheet()).O;
        }
        aw5 aw5Var = this.parentLayout;
        if ((aw5Var instanceof ActionBarLayout) && ((ActionBarLayout) aw5Var).u() != null && (((ActionBarLayout) this.parentLayout).u().getLastSheet() instanceof rx)) {
            rx rxVar = (rx) ((ActionBarLayout) this.parentLayout).u().getLastSheet();
            if (rxVar.s()) {
                return rxVar.O;
            }
            return null;
        }
        return null;
    }

    public vv5 getBackButtonState() {
        a aVar = this.actionBar;
        if (aVar != null) {
            return aVar.getBackButtonState();
        }
        return null;
    }

    public zh0 getBaseSimpleGlass() {
        zh0 zh0Var = this.simpleGlass;
        if (zh0Var == null) {
            zh0 zh0Var2 = new zh0(this.glassEngine, new i6(this, (byte) 3));
            this.simpleGlass = zh0Var2;
            return zh0Var2;
        }
        return zh0Var;
    }

    public int getBottomInset() {
        return this.bottomInset;
    }

    public s31 getBulletinDelegate() {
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

    public gz2 getContactsController() {
        return gz2.r(getAccountInstance().a);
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

    public bw3 getDownloadController() {
        return bw3.q(getAccountInstance().a);
    }

    public xy3 getEdgeToEdgeSupportMode() {
        if (isSupportEdgeToEdge()) {
            return xy3.b;
        }
        return xy3.a;
    }

    public kj4 getFileLoader() {
        return kj4.H(getAccountInstance().a);
    }

    public boolean getFragmentBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public e getFragmentForAlert(int i) {
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && aw5Var.getFragmentStack().size() > i + 1) {
            return (e) this.parentLayout.getFragmentStack().get((this.parentLayout.getFragmentStack().size() - 2) - i);
        }
        return this;
    }

    public View getFragmentView() {
        return this.fragmentView;
    }

    public i45 getGiftAuctionsController() {
        return i45.c(getAccountInstance().a);
    }

    public boolean getInPassivePreviewMode() {
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) aw5Var;
            if ((actionBarLayout.h && actionBarLayout.N == null) || actionBarLayout.e0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public zm0 getItemOptionsGlassColors() {
        return null;
    }

    public uh0 getLastSheet() {
        ArrayList<uh0> arrayList = this.sheetsStack;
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

    public kub getLastStoryViewer() {
        ArrayList<uh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if ((this.sheetsStack.get(size) instanceof kub) && this.sheetsStack.get(size).s()) {
                    return (kub) this.sheetsStack.get(size);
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

    public bn9 getListViewForSimpleGlass() {
        return null;
    }

    public jp6 getLocationController() {
        return jp6.f(getAccountInstance().a);
    }

    public MediaController getMediaController() {
        return MediaController.x();
    }

    public l47 getMediaDataController() {
        return l47.d0(getAccountInstance().a);
    }

    public ep7 getMessagesController() {
        return ep7.s1(getAccountInstance().a);
    }

    public sr7 getMessagesStorage() {
        return sr7.a0(getAccountInstance().a);
    }

    public int getNavigationBarColor() {
        int u0 = j6c.u0(j6c.U6, getResourceProvider());
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                uh0 uh0Var = this.sheetsStack.get(i);
                if (uh0Var.w()) {
                    u0 = uh0Var.e(u0);
                }
            }
        }
        return u0;
    }

    public v18 getNotificationCenter() {
        return v18.f(getAccountInstance().a);
    }

    public t38 getNotificationsController() {
        return t38.n(getAccountInstance().a);
    }

    public SharedPreferences getNotificationsSettings() {
        return getAccountInstance().d();
    }

    public kub getOrCreateStoryViewer(int i) {
        kub kubVar;
        ArrayList<uh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        kub kubVar2 = null;
        if (!arrayList.isEmpty() && (y40.g(1, this.sheetsStack) instanceof kub)) {
            kubVar = (kub) y40.g(1, this.sheetsStack);
        } else {
            kubVar = null;
        }
        if (kubVar != null && kubVar.h != i) {
            kubVar.o(true);
            removeSheet(kubVar);
        } else {
            kubVar2 = kubVar;
        }
        if (kubVar2 == null) {
            kub kubVar3 = new kub(this);
            aw5 aw5Var = this.parentLayout;
            if (aw5Var != null && ((ActionBarLayout) aw5Var).b) {
                kubVar3.u1 = true;
            }
            this.sheetsStack.add(kubVar3);
            updateSheetsVisibility();
            return kubVar3;
        }
        return kubVar2;
    }

    public Activity getParentActivity() {
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null) {
            return aw5Var.getParentActivity();
        }
        return null;
    }

    public aw5 getParentLayout() {
        return this.parentLayout;
    }

    public int getPreviewHeight() {
        return -1;
    }

    public f6c getResourceProvider() {
        return this.resourceProvider;
    }

    public cfa getScrollViewForSimpleGlass() {
        return null;
    }

    public lea getSecretChatHelper() {
        return lea.i(getAccountInstance().a);
    }

    public noa getSendMessagesHelper() {
        return noa.B(getAccountInstance().a);
    }

    public z2b getSimpleActionBar() {
        return this.simpleActionBar;
    }

    public i3b getSimpleMenuOverlay() {
        ViewGroup viewGroup;
        e eVar = this.simpleMenuOverlayHost;
        if (eVar != null && eVar.fragmentView != null) {
            return eVar.getSimpleMenuOverlay();
        }
        View view = this.fragmentView;
        if (view instanceof FrameLayout) {
            viewGroup = (ViewGroup) view;
        } else {
            z2b z2bVar = this.simpleActionBar;
            if (z2bVar != null && (z2bVar.getParent() instanceof FrameLayout)) {
                viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            } else {
                return null;
            }
        }
        i3b i3bVar = this.simpleMenuOverlay;
        if (i3bVar == null || i3bVar.getParent() != viewGroup) {
            i3b i3bVar2 = this.simpleMenuOverlay;
            if (i3bVar2 != null) {
                i3bVar2.a(false);
                cm.E2(this.simpleMenuOverlay);
            }
            i3b i3bVar3 = new i3b(viewGroup.getContext());
            this.simpleMenuOverlay = i3bVar3;
            viewGroup.addView(i3bVar3, new FrameLayout.LayoutParams(-1, -1));
        }
        return this.simpleMenuOverlay;
    }

    public ArrayList<o7c> getThemeDescriptions() {
        return new ArrayList<>();
    }

    public int getThemedColor(int i) {
        return j6c.u0(i, getResourceProvider());
    }

    public Drawable getThemedDrawable(String str) {
        return j6c.P0(str);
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
        return j6c.U0(str);
    }

    public ztc getUserConfig() {
        return ztc.h(getAccountInstance().a);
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
        ArrayList<uh0> arrayList = this.sheetsStack;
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
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && aw5Var.getLastFragment() == this) {
            return true;
        }
        return false;
    }

    public boolean isLightStatusBar() {
        int v0;
        if (getLastStoryViewer() == null || getLastStoryViewer().K0) {
            if (!hasForceLightStatusBar() || j6c.A0().o()) {
                f6c resourceProvider = getResourceProvider();
                int i = j6c.m8;
                a aVar = this.actionBar;
                if (aVar != null && aVar.B()) {
                    i = j6c.q8;
                } else if (this.simpleActionBar != null) {
                    i = j6c.U6;
                }
                if (resourceProvider != null) {
                    v0 = resourceProvider.f(i);
                } else {
                    v0 = j6c.v0(null, i, true);
                }
                if (lq2.h(v0) <= 0.699999988079071d) {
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
                uh0 uh0Var = this.sheetsStack.get(i);
                if ((uh0Var instanceof kub) && view == ((kub) uh0Var).s) {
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
                z2b z2bVar = this.simpleActionBar;
                if (z2bVar != null) {
                    title = z2bVar.getTitle();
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
            pj4.g(e, true);
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.H0 = false;
            aVar.V();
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
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            z2bVar.setEnabled(false);
        }
        if (hasForceLightStatusBar() && !cm.R1() && getParentLayout().getLastFragment() == this && getParentActivity() != null && !this.finishing) {
            Activity parentActivity = getParentActivity();
            if (j6c.v0(null, j6c.m8, false) == -1) {
                z = true;
            } else {
                z = false;
            }
            cm.n3(parentActivity, z);
        }
        ArrayList<uh0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                uh0 uh0Var = this.sheetsStack.get(size);
                uh0Var.b(false);
                uh0Var.a(true);
                this.sheetsStack.remove(size);
            }
        }
    }

    public cod onInsetsInternal(View view, cod codVar) {
        int i;
        int i2 = 0;
        u16 I0 = cm.I0(codVar, false);
        this.mSystemInsets = I0;
        ViewGroup viewGroup = this.listViewForSimpleGlass;
        if (viewGroup != null) {
            z2b z2bVar = this.simpleActionBar;
            if (z2bVar != null && z2bVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, cm.m);
            } else {
                i = this.mSystemInsets.b;
            }
            zh0.i(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
        }
        if (this.navigationBarFadeView != null) {
            if (this.mSystemInsets.d < cm.M(40.0f)) {
                i2 = 8;
            }
            this.navigationBarFadeView.getLayoutParams().height = this.mSystemInsets.d;
            this.navigationBarFadeView.setVisibility(i2);
        }
        int i3 = I0.a;
        int i4 = I0.b;
        int i5 = I0.c;
        int i6 = I0.d;
        this.bottomInset = i6;
        onInsets(i3, i4, i5, i6);
        return cod.b;
    }

    public void onPause() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.H0 = false;
            aVar.V();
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
        i3b i3bVar = this.simpleMenuOverlay;
        if (i3bVar != null) {
            i3bVar.a(false);
        }
        this.isPaused = true;
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing() && dismissDialogOnPause(this.visibleDialog)) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        if (getLastStoryViewer() != null) {
            kub lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.v1 = true;
            jub jubVar = lastStoryViewer.D0;
            if (jubVar != null) {
                jubVar.release(null);
                lastStoryViewer.D0 = null;
            }
            if (!am6.b(lastStoryViewer.E0)) {
                xl6 xl6Var = lastStoryViewer.H0;
                if (xl6Var != null) {
                    xl6Var.e(0L, null);
                }
                wl6 wl6Var = lastStoryViewer.E0;
                if (wl6Var != null) {
                    if (wl6Var.n) {
                        wl6Var.d();
                    } else {
                        wl6Var.h();
                    }
                    lastStoryViewer.E0 = null;
                }
            }
            nu9 nu9Var = lastStoryViewer.x1;
            if (nu9Var != null) {
                nu9Var.b();
            }
            getLastStoryViewer().U();
        }
    }

    public void onRemoveFromParent() {
        ArrayList<uh0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            updateSheetsVisibility();
        }
    }

    public void onResume() {
        this.isPaused = false;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.H0 = true;
            aVar.V();
        }
        if (getLastStoryViewer() != null) {
            kub lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.v1 = false;
            if (!o.u().Z && lastStoryViewer.x() != null) {
                lastStoryViewer.x().W0(false);
            }
            nu9 nu9Var = lastStoryViewer.x1;
            if (nu9Var != null) {
                nu9Var.a(false);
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
        bn9 bn9Var;
        int i;
        View createView = createView(context);
        bn9 listViewForSimpleGlass = getListViewForSimpleGlass();
        cfa scrollViewForSimpleGlass = getScrollViewForSimpleGlass();
        if (listViewForSimpleGlass != null) {
            bn9Var = listViewForSimpleGlass;
        } else {
            bn9Var = scrollViewForSimpleGlass;
        }
        this.listViewForSimpleGlass = bn9Var;
        if (bn9Var != null && (createView instanceof FrameLayout)) {
            zh0 baseSimpleGlass = getBaseSimpleGlass();
            View view = this.simpleActionBar;
            if (view == null) {
                view = this.actionBar;
            }
            if (listViewForSimpleGlass != null) {
                baseSimpleGlass.j((FrameLayout) createView, listViewForSimpleGlass, view, this.resourceProvider);
            } else if (scrollViewForSimpleGlass != null) {
                FrameLayout frameLayout = (FrameLayout) createView;
                f6c f6cVar = this.resourceProvider;
                baseSimpleGlass.n = frameLayout;
                baseSimpleGlass.o = scrollViewForSimpleGlass;
                baseSimpleGlass.p = new yh0(scrollViewForSimpleGlass, frameLayout, (byte) 0);
                b95 b95Var = baseSimpleGlass.a;
                b95Var.getClass();
                scrollViewForSimpleGlass.P.add(new v85(b95Var, scrollViewForSimpleGlass));
                w85 w85Var = new w85(b95Var);
                ArrayList arrayList = scrollViewForSimpleGlass.N;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    scrollViewForSimpleGlass.N = arrayList;
                }
                if (!arrayList.contains(w85Var)) {
                    scrollViewForSimpleGlass.N.add(w85Var);
                }
                scrollViewForSimpleGlass.setClipToPadding(false);
                baseSimpleGlass.l(frameLayout, view, f6cVar);
            }
            if (useFadeDrawableForActionBar() && view != null) {
                view.setBackground(baseSimpleGlass.b(view));
            }
            ViewGroup viewGroup = this.listViewForSimpleGlass;
            z2b z2bVar = this.simpleActionBar;
            if (z2bVar != null && z2bVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, cm.m);
            } else {
                i = this.mSystemInsets.b;
            }
            zh0.i(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
            if (drawEdgeNavigationBar()) {
                View view2 = new View(context);
                this.navigationBarFadeView = view2;
                view2.setBackground(baseSimpleGlass.d(view2));
                FrameLayout.LayoutParams e = zdf.e(-1, 0, 80);
                e.height = this.mSystemInsets.d;
                ((FrameLayout) createView).addView(this.navigationBarFadeView, e);
            }
        }
        onViewCreated(createView);
        return createView;
    }

    public boolean presentFragment(e eVar, boolean z, boolean z2) {
        aw5 aw5Var;
        if (allowPresentFragment() && (aw5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) aw5Var;
            actionBarLayout.getClass();
            xv5 xv5Var = new xv5(eVar);
            xv5Var.b = z;
            xv5Var.c = z2;
            xv5Var.d = true;
            xv5Var.e = false;
            xv5Var.f = null;
            if (actionBarLayout.Q(xv5Var)) {
                return true;
            }
        }
        return false;
    }

    public boolean presentFragmentAsPreview(e eVar) {
        aw5 aw5Var;
        if (allowPresentFragment() && (aw5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) aw5Var;
            actionBarLayout.getClass();
            xv5 xv5Var = new xv5(eVar);
            xv5Var.e = true;
            if (actionBarLayout.Q(xv5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean presentFragmentAsPreviewWithMenu(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        aw5 aw5Var;
        if (allowPresentFragment() && (aw5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) aw5Var;
            actionBarLayout.getClass();
            xv5 xv5Var = new xv5(eVar);
            xv5Var.e = true;
            xv5Var.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
            if (actionBarLayout.Q(xv5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void removeSelfFromStack(boolean z) {
        aw5 aw5Var;
        if (!this.isFinished && (aw5Var = this.parentLayout) != null) {
            Dialog dialog = this.parentDialog;
            if (dialog != null) {
                dialog.dismiss();
            } else {
                ((ActionBarLayout) aw5Var).b0(this, z);
            }
        }
    }

    public void removeSheet(uh0 uh0Var) {
        ArrayList<uh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(uh0Var);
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
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) aw5Var;
            actionBarLayout.b1 = true;
            Runnable runnable = actionBarLayout.e;
            if (runnable != null && actionBarLayout.d == null) {
                cm.r(runnable);
                actionBarLayout.e.run();
                actionBarLayout.e = null;
            }
        }
    }

    public void setBulletinDelegate(s31 s31Var) {
        this.bulletinDelegate = s31Var;
    }

    public void setCurrentAccount(int i) {
        if (this.fragmentView == null) {
            this.currentAccount = i;
        } else {
            wzb.b("trying to set current account when fragment UI already created");
        }
    }

    public void setFinishing(boolean z) {
        this.finishing = z;
    }

    public void setFragmentPanTranslationOffset(int i) {
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null) {
            aw5Var.setFragmentPanTranslationOffset(i);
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
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            z2bVar.setOccupyStatusBar(!this.inPreviewMode);
        }
    }

    public void setKeyboardHeightFromParent(int i) {
        if (this.sheetsStack != null) {
            for (int i2 = 0; i2 < this.sheetsStack.size(); i2++) {
                uh0 uh0Var = this.sheetsStack.get(i2);
                if (uh0Var != null) {
                    uh0Var.g(i);
                }
            }
        }
    }

    public void setNavigationBarColor(int i) {
        boolean z;
        if (!isSupportEdgeToEdge()) {
            Activity parentActivity = getParentActivity();
            if (parentActivity instanceof LaunchActivity) {
                ((LaunchActivity) parentActivity).D0(i);
            } else if (parentActivity != null) {
                Window window = parentActivity.getWindow();
                if (Build.VERSION.SDK_INT >= 26 && window != null) {
                    window.getNavigationBarColor();
                }
            }
            if (cm.B(i) >= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            cm.k3(parentActivity, z);
            aw5 aw5Var = this.parentLayout;
            if (aw5Var != null) {
                aw5Var.setNavigationBarColor(i);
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
            b95 b95Var = this.glassEngine;
            RectF rectF2 = b95Var.e;
            if (rectF == null) {
                if (!rectF2.isEmpty()) {
                    rectF2.setEmpty();
                    b95Var.f = true;
                }
            } else if (!rectF2.equals(rectF)) {
                rectF2.set(rectF);
                b95Var.f = true;
            }
            this.simpleGlass.k = runnable;
        }
    }

    public void setParentLayout(aw5 aw5Var) {
        boolean z;
        aw5 aw5Var2;
        boolean z2;
        ViewGroup viewGroup;
        if (this.parentLayout != aw5Var) {
            this.parentLayout = aw5Var;
            if (aw5Var != null && ((ActionBarLayout) aw5Var).f) {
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
                        pj4.g(e, true);
                    }
                }
                aw5 aw5Var3 = this.parentLayout;
                if (aw5Var3 != null && aw5Var3.getView().getContext() != this.fragmentView.getContext()) {
                    this.fragmentView = null;
                    clearSheets();
                }
            }
            if (this.actionBar != null) {
                aw5 aw5Var4 = this.parentLayout;
                if (aw5Var4 != null && aw5Var4.getView().getContext() != this.actionBar.getContext()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a aVar = this.actionBar;
                if ((aVar.O || z2) && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                    try {
                        viewGroup.removeViewInLayout(this.actionBar);
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                    }
                }
                if (z2) {
                    this.actionBar = null;
                }
            }
            if (this.simpleActionBar != null && (aw5Var2 = this.parentLayout) != null && aw5Var2.getView().getContext() != this.simpleActionBar.getContext()) {
                cm.E2(this.simpleActionBar);
                this.simpleActionBar = null;
            }
            if (this.parentLayout != null && useSimpleActionBar()) {
                if (this.simpleActionBar == null) {
                    z2b createSimpleActionBar = createSimpleActionBar(this.parentLayout.getView().getContext());
                    this.simpleActionBar = createSimpleActionBar;
                    createSimpleActionBar.setMenuOverlayProvider(new rh0(this, (byte) 0));
                    return;
                }
                return;
            }
            aw5 aw5Var5 = this.parentLayout;
            if (aw5Var5 != null && this.actionBar == null) {
                a createActionBar = createActionBar(aw5Var5.getView().getContext());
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

    public void setPreviewDelegate(wh0 wh0Var) {
        this.previewDelegate = wh0Var;
    }

    public void setRemovingFromStack(boolean z) {
        this.removingFromStack = z;
    }

    public void setResourceProvider(f6c f6cVar) {
        this.resourceProvider = f6cVar;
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
        if (aVar != null && aVar.O) {
            setTitleOverlayText(str, i, runnable);
        }
    }

    public void setVisibleDialog(Dialog dialog) {
        this.visibleDialog = dialog;
    }

    public void setupBulletinGlass(w41 w41Var) {
        float f;
        a41 a41Var = w41Var.e;
        if (this.simpleGlass != null && this.fragmentView != null && a41Var != null && a41Var.canHaveGlassBackground()) {
            final hn0 c = this.simpleGlass.c.c(a41Var, null, false);
            c.q(pfe.c(getResourceProvider()));
            if (w41Var.l) {
                f = 24.0f;
            } else {
                f = 16.0f;
            }
            c.s(cm.M(f));
            a41Var.setGlassBackground(c, new Runnable() {
                @Override
                public final void run() {
                    b95 b95Var = e.this.glassEngine;
                    ArrayList arrayList = b95Var.c;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((a95) arrayList.get(size)).b == c && ((a95) arrayList.remove(size)).i) {
                            b95Var.f = true;
                        }
                    }
                }
            });
        }
    }

    public boolean shouldOverrideSlideTransition(boolean z, boolean z2) {
        return false;
    }

    public aw5[] showAsSheet(e eVar, vh0 vh0Var) {
        if (getParentActivity() == null) {
            return null;
        }
        aw5[] aw5VarArr = {new uv5(getParentActivity(), new l0(r8, (byte) 29))};
        aw5VarArr[0].setIsSheet(true);
        LaunchActivity.L1.T.add(aw5VarArr[0]);
        eVar.onTransitionAnimationStart(true, false);
        d dVar = new d(getParentActivity(), eVar.getResourceProvider(), vh0Var, eVar.isSupportEdgeToEdge(), eVar, aw5VarArr, r8);
        jz0[] jz0VarArr = {dVar};
        if (vh0Var != null) {
            dVar.m0(false);
            jz0VarArr[0].W0 = vh0Var.a;
        }
        jz0 jz0Var = jz0VarArr[0];
        eVar.parentDialog = jz0Var;
        jz0Var.T0 = true;
        jz0Var.show();
        return aw5VarArr;
    }

    public Dialog showDialog(Dialog dialog, boolean z, DialogInterface.OnDismissListener onDismissListener) {
        aw5 aw5Var;
        if (dialog != null && (aw5Var = this.parentLayout) != null && !((ActionBarLayout) aw5Var).y()) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) this.parentLayout;
            if (!actionBarLayout.U && (z || !actionBarLayout.h())) {
                ArrayList<uh0> arrayList = this.sheetsStack;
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
                    pj4.g(e, true);
                }
                try {
                    this.visibleDialog = dialog;
                    dialog.setCanceledOnTouchOutside(true);
                    this.visibleDialog.setOnDismissListener(new cg(this, onDismissListener, (byte) 2));
                    this.visibleDialog.show();
                    return this.visibleDialog;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
            }
        }
        return null;
    }

    public boolean showSimpleMenu(View view, RectF rectF, int i, int i2, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, Runnable runnable) {
        i3b simpleMenuOverlay;
        if (this.simpleGlass != null && this.simpleActionBar != null && view.isAttachedToWindow() && view.getWidth() > 0 && (simpleMenuOverlay = getSimpleMenuOverlay()) != null) {
            if (simpleMenuOverlay.L) {
                return true;
            }
            l3b l3bVar = this.simpleButtonMenuHost;
            if (l3bVar == null) {
                l3bVar = new l3b(simpleMenuOverlay, this.simpleGlass, getResourceProvider());
                this.simpleButtonMenuHost = l3bVar;
            }
            l3b l3bVar2 = l3bVar;
            if (!l3bVar.f) {
                l3bVar.e = view;
            }
            boolean z2 = l3bVar2.f;
            if (!z2) {
                l3bVar2.n = z;
            }
            if (!z2) {
                l3bVar2.r = rectF;
                l3bVar2.s = i;
                l3bVar2.w = i2;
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
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && (activity = (actionBarLayout = (ActionBarLayout) aw5Var).U0) != null) {
            if (actionBarLayout.d0) {
                AnimatorSet animatorSet = actionBarLayout.O;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    actionBarLayout.O = null;
                }
                if (actionBarLayout.I0 != null) {
                    actionBarLayout.G();
                } else if (actionBarLayout.J0 != null) {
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
                uh0 uh0Var = this.sheetsStack.get(i);
                boolean z = true;
                if (i != this.sheetsStack.size() - 1 || !this.isFullyVisible) {
                    z = false;
                }
                uh0Var.b(z);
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
        aw5 aw5Var;
        if (this.isFinished || (aw5Var = this.parentLayout) == null) {
            return false;
        }
        this.finishing = true;
        ((ActionBarLayout) aw5Var).j(z, false);
        return true;
    }

    public boolean presentFragment(e eVar, boolean z) {
        aw5 aw5Var;
        return allowPresentFragment() && (aw5Var = this.parentLayout) != null && ((ActionBarLayout) aw5Var).S(eVar, z);
    }

    public boolean presentFragment(e eVar) {
        aw5 aw5Var;
        return allowPresentFragment() && (aw5Var = this.parentLayout) != null && ((ActionBarLayout) aw5Var).R(eVar);
    }

    public boolean presentFragment(xv5 xv5Var) {
        aw5 aw5Var;
        return allowPresentFragment() && (aw5Var = this.parentLayout) != null && ((ActionBarLayout) aw5Var).Q(xv5Var);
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

    public kub getOrCreateStoryViewer() {
        ArrayList<uh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        kub kubVar = (arrayList.isEmpty() || !(y40.g(1, this.sheetsStack) instanceof kub)) ? null : (kub) y40.g(1, this.sheetsStack);
        if (kubVar == null) {
            kubVar = new kub(this);
            aw5 aw5Var = this.parentLayout;
            if (aw5Var != null && ((ActionBarLayout) aw5Var).b) {
                kubVar.u1 = true;
            }
            this.sheetsStack.add(kubVar);
            updateSheetsVisibility();
        }
        return kubVar;
    }

    public boolean showSimpleMenu(View view, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, Runnable runnable) {
        return showSimpleMenu(view, null, 0, 0, actionBarPopupWindow$ActionBarPopupWindowLayout, z, runnable);
    }

    public void showSimpleMenu(View view, y56 y56Var, boolean z) {
        showSimpleMenu(view, y56Var, z, 0, 0);
    }

    public void showSimpleMenu(View view, y56 y56Var, boolean z, int i, int i2) {
        ViewGroup viewGroup = y56Var.H;
        if ((viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) && showSimpleMenu(view, null, i, i2, (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup, z, null)) {
            y56Var.p = new sh0(this, (byte) 0);
        } else {
            y56Var.c0();
        }
    }

    public aw5[] showAsSheet(e eVar) {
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
