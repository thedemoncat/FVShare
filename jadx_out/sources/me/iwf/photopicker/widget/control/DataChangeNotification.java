package me.iwf.photopicker.widget.control;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes50.dex */
public final class DataChangeNotification {
    private static DataChangeNotification mNotification = new DataChangeNotification();
    private Map<IssueKey, Set<DataChangeObserver>> mIssueDataChangeObserverMap = new HashMap();
    private Map<String, Integer> mObserverDefMaxCount = new HashMap();
    private Map<String, Set<OnDataChangeObserver>> mObservers = new HashMap();

    private final class DataChangeObserver {
        private ObserverGroup mGroup;
        private OnDataChangeObserver mObserver;

        /* synthetic */ DataChangeObserver(DataChangeNotification x0, OnDataChangeObserver x1, ObserverGroup x2, C17111 x3) {
            this(x1, x2);
        }

        private DataChangeObserver(OnDataChangeObserver observer, ObserverGroup group) {
            this.mObserver = observer;
            this.mGroup = group;
        }
    }

    public static DataChangeNotification getInstance() {
        return mNotification;
    }

    private DataChangeNotification() {
    }

    public void addObserver(IssueKey issue, OnDataChangeObserver observer) {
        addObserver(issue, observer, null);
    }

    private void checkObserver(OnDataChangeObserver observer) {
        String type = observer.getClass().getName();
        int maxCount = 2;
        if (this.mObserverDefMaxCount.get(type) != null) {
            maxCount = this.mObserverDefMaxCount.get(type).intValue();
        }
        Set<OnDataChangeObserver> observers = this.mObservers.get(type);
        if (observers == null) {
            observers = new HashSet<>();
            this.mObservers.put(type, observers);
        }
        if (observers.size() > 1) {
            removeObserver(observer);
        }
        observers.add(observer);
        if (observers.size() > maxCount) {
            throw new IllegalArgumentException("repeat register, observer = " + type);
        }
    }

    public void addObserver(IssueKey issue, OnDataChangeObserver observer, ObserverGroup group) {
        Set<DataChangeObserver> dataChangeObserverSet = this.mIssueDataChangeObserverMap.get(issue);
        if (dataChangeObserverSet == null) {
            dataChangeObserverSet = new HashSet<>();
            this.mIssueDataChangeObserverMap.put(issue, dataChangeObserverSet);
        }
        boolean bFound = false;
        for (DataChangeObserver dataChangeObserver : dataChangeObserverSet) {
            if (dataChangeObserver.mObserver == observer) {
                bFound = true;
                break;
            }
        }
        if (!bFound) {
            dataChangeObserverSet.add(new DataChangeObserver(this, observer, group, null));
        }
    }

    public void removeObserver(OnDataChangeObserver observer) {
        for (Set<DataChangeObserver> dataChangeObserverSet : this.mIssueDataChangeObserverMap.values()) {
            Iterator<DataChangeObserver> iterator = dataChangeObserverSet.iterator();
            while (iterator.hasNext()) {
                DataChangeObserver dataChangeObserver = iterator.next();
                if (observer == dataChangeObserver.mObserver) {
                    iterator.remove();
                }
            }
        }
        String type = observer.getClass().getName();
        Set<OnDataChangeObserver> observers = this.mObservers.get(type);
        if (observers != null) {
            observers.remove(observer);
        }
    }

    public void removeObserver(ObserverGroup group) {
        for (Set<DataChangeObserver> dataChangeObserverSet : this.mIssueDataChangeObserverMap.values()) {
            Iterator<DataChangeObserver> iterator = dataChangeObserverSet.iterator();
            while (iterator.hasNext()) {
                DataChangeObserver dataChangeObserver = iterator.next();
                if (group == dataChangeObserver.mGroup) {
                    iterator.remove();
                }
            }
        }
        ObserverGroup.removeGroup(group);
    }

    public void notifyDataChanged(IssueKey issue) {
        notifyDataChanged(issue, null);
    }

    public void notifyDataChanged(IssueKey issue, Object o) {
        Set<DataChangeObserver> dataChangeObserverSet = this.mIssueDataChangeObserverMap.get(issue);
        if (dataChangeObserverSet != null) {
            for (DataChangeObserver dataChangeObserver : dataChangeObserverSet) {
                dataChangeObserver.mObserver.onDataChanged(issue, o);
            }
        }
    }
}
