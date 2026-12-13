// Last updated: 12/13/2026, 9:05:46 AM
function createCounter(initialValue = 0) {
  let count = initialValue;

  return {
    increment: () => {
      count++;
      return count;
    },
    decrement: () => {
      count--;
      return count;
    },
    reset: () => {
      count = initialValue;
      return count;
    },
    getValue: () => {
        return count;
    }
  };
}
