import numpy as np
import matplotlib.pyplot as plt

def f_1a(x):
    # Map x to the fundamental interval [0, 4)
    # The period is L = 4
    L = 4
    x_mod = x % L
    
    # Define the piecewise function within the fundamental interval
    if 0 < x_mod < 2:
        return 8
    elif 2 < x_mod < 4:
        return -8
    else:
        # Handle boundary points (can be 8 or -8, or average to 0)
        # For plotting purposes, we return a value (e.g., 0 or 8)
        # We handle points visually using plot style
        return 8 

# Vectorize the function to apply it to a numpy array
f_1a_vec = np.vectorize(f_1a)

# Generate x values
x_values = np.linspace(-4, 8, 1000, endpoint=False)
y_values = f_1a_vec(x_values)

# Plotting
plt.figure(figsize=(10, 4))
plt.plot(x_values, y_values, drawstyle='steps-pre') # Use steps-pre for a clearer step visualization
plt.title('Graph of Function 1.a (Period 4)')
plt.xlabel('x')
plt.ylabel('f(x)')
plt.grid(True)
plt.axhline(0, color='black',linewidth=0.5)
plt.axvline(0, color='black',linewidth=0.5)
plt.show()
