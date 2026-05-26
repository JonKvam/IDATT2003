package edu.ntnu.prog2.observer;

/**
 * Interface for observers in the observer design pattern.
 *
 * <p>Classes implementing this interface can register themselves
 * with an observable object and will be notified whenever the observable object
 * changes states</p>
 *
 * @author Nicolai
 */
public interface Observer {

  /**
   * Called when the observed object changes state.
   */
  void update();
}
